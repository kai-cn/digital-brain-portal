#export
jarName=${jarPackageName}-${jarVersion}
#docker的版本号
dockerVersion=${jarVersion}
DB_CONN=`echo $DB_CONN_STR |sed "s/\//\\\\\\\\\//g"`

#toPath=/root/${serverFolder}/
toPath=`pwd`
echo "${toPath}"

dockerPath="${dockerHubAddr}/${dockerName}:${dockerVersion}"

echo "###下载jar###"
wget ${jarRepoPre}/$jarPackageName/$jarVersion/${jarName}.jar -q
echo "ips:${RUN_SERVER_IPS}"
MSNAMES=(${MS_NAMES})
RUNSERVERIPS=(${RUN_SERVER_IPS//,/ })
#(${RUN_SERVER_IPS})
HTTPPORTS=(${HTTP_PORTS})
i=0

for IP in ${RUNSERVERIPS[@]} ;do
    echo "##############################"
    echo "##############create config for ${IP} ...################"
    MSNAME=${MSNAMES}
    HTTPPORT=${HTTPPORTS[$i]}
    IP_NUM=${IP##*.}
    DOCKER_NAME=${dockerName}:${dockerVersion}
    dockerPath="${dockerHubAddr}/${DOCKER_NAME}"
    dockerInstaceName=${MSNAME}-${HTTPPORT}

    echo "MSNAME:$MSNAME , HTTPPORT: $HTTPPORT , IP_NUM: $IP_NUM ,DOCKER_NAME: $DOCKER_NAME , dockerPath: $dockerPath ,dockerInstaceName: $dockerInstaceName"
    echo "####根据模板生成startup.sh###，IP_NUM：${IP_NUM} DOCKER_NAME:${DOCKER_NAME} jarName:${jarName}"
        tr -d '\r' < Template${startupFileName} > ${IP_NUM}${startupFileName}
        sed  -i  "s/{{JAR_NAME}}/$jarName/g;" ${IP_NUM}${startupFileName}
        # cat ${IP_NUM}${startupFileName}

    #SERVER_IP  CONSUL_IP  CONSUL_PORT {{REDIS_NODES}}
    echo "####新生成application.properties###"
        tr -d '\r' < Templateapplication.properties > ${IP_NUM}application.properties
        sed  -i  "s/{{SERVER_IP}}/$IP/g;s/{{MS_NAME}}/$MSNAME/g;s/{{HTTP_PORT}}/$HTTPPORT/g;s/{{DB_CONN}}/$DB_CONN/g;s/{{DB_USERNAME}}/$DB_USERNAME/g;s/{{DB_PWD}}/$DB_PASSWORD/g;" ${IP_NUM}application.properties
        sed  -i  "s/{{CONSUL_IP}}/$CONSUL_IP/g;s/{{CONSUL_PORT}}/$CONSUL_PORT/g;s/{{REDIS_IP}}/$REDIS_IP/g;s/{{REDIS_PORT}}/$REDIS_PORT/g;s/{{REDIS1_IP}}/$REDIS1_IP/g;s/{{REDIS1_PORT}}/$REDIS1_PORT/g;" ${IP_NUM}application.properties
        sed  -i  "s/{{MS_SERVER_NAME}}/$MS_SERVER_NAME/g;s/{{MS_SERVER1_NAME}}/$MS_SERVER1_NAME/g;" ${IP_NUM}application.properties
    #cat ${IP_NUM}application.properties
       ssh root@${IP} "  rm -rf /data/${dockerInstaceName}/chain-gateway-config/ ;  mkdir -p /data/${dockerInstaceName}/chain-gateway-config/ "
       scp ${IP_NUM}application.properties  $root@${IP}:/data/${dockerInstaceName}/chain-gateway-config/application.properties

    echo "####新生成dockerfile文件，并替换生成Dockerfile模板###"
        cp TemplateDockerfile  ${IP_NUM}Dockerfile
        sed  -i  "s/{{JAR_NAME}}/$jarName/g;s/{{PROPERTIES_NAME}}/${IP_NUM}application.properties/g;s/{{STARTUP_NAME}}/${IP_NUM}${startupFileName}/g; "  ${IP_NUM}Dockerfile
        # cat ${IP_NUM}Dockerfile


    echo "####构建新docker####  dockerPath:${dockerPath},toPath:${toPath}"
    docker build -t ${dockerPath}   $toPath   -f  ${IP_NUM}Dockerfile

    echo "####上传docker####"
    docker push ${dockerPath}
    sleep 3
     execScript="
        docker stop  ${dockerInstaceName} ;
        docker rm ${dockerInstaceName} ;
        docker rmi  -f ${dockerPath} ;
        docker run -d   --name ${dockerInstaceName}  --restart=always \
         -v /data/${dockerInstaceName}/chain-gateway-config/:/chain-config/  \
         --label aliyun.logs.gatewaylog=stdout  \
         --label aliyun.logs.gatewaylog.tags=\"IP=${IP},Version=${jarVersion}\"  \
         -p ${HTTPPORT}:${HTTPPORT}   ${dockerPath} ;
        #docker logs   ${dockerInstaceName}
    ";
   echo "####执行docker####"
   ssh root@$IP "${execScript}"

  let i++

 done

# docker run -d   --name spc-chain-baas-api-dev-8081  --restart=always   -p 8081:8081 10.31.0.45:5000/spc-chain-baas-api-boot_dev-54:1.0