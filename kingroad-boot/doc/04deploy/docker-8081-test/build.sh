#!/usr/bin/env bash
#yum install dos2unix
#dos2unix **.sh 进行转换
echo  -e "\n#####################加载环境变量  start ################################"

source env.sh
export
echo  -e "\n#####################加载环境变量  end ################################"

execFileName=docker.sh


echo  -e "\n#####################编译JAR  start ################################"
deployDir=`pwd`
cd ../
rootDir=`pwd`
cd ../
#在这里编译有问题，说明不能采用git Base编译，要预先采用原生cmd的编译
#mvn clean install -DskipTests
echo "rootDir:$rootDir"
cd ${rootDir}
mvn clean deploy -DskipTests
echo  -e "\n#####################编译JAR  end ################################"

sleep 1

jarPath="${rootDir}/target/";
dockerfilePath="${rootDir}/${folder}/";

#到服务器上创建目录
toPath=/home/sparkchain/${serverFolder}/

echo  -e "\n#####################upload config files  start ################################"
echo "${adminUser}@${adminIp}"
ssh  ${adminUser}@${adminIp}  "rm -rf  $toPath ; mkdir -p $toPath"

#复制模板和执行文件
scp  ${dockerfilePath}$execFileName  $adminUser@$adminIp:${toPath}${execFileName}
scp  ${dockerfilePath}$startupFileName  $adminUser@$adminIp:${toPath}Template${startupFileName}
scp  ${dockerfilePath}Dockerfile  $adminUser@$adminIp:${toPath}TemplateDockerfile
scp  ${dockerfilePath}application.properties  $adminUser@$adminIp:${toPath}Templateapplication.properties
scp  ${dockerfilePath}env.sh  $adminUser@$adminIp:${toPath}env.sh
echo  -e "\n#####################upload config files  end ################################"

#scp ${jarPath}${jarName}.jar  sparkchain@$adminIp:${toPath}${jarName}.jar

#执行命令文件
echo  $toPath

echo  -e "\n#####################exec docker build start ################################"
jarPackageName=`mvn help:evaluate -Dexpression=project.name | grep "^[^\[]"`
jarVersion=`mvn help:evaluate -Dexpression=project.version | grep "^[^\[]"`
echo  "$jarPackageName,$jarVersion "
sleep 1
ssh $adminUser@$adminIp "
   cd ${toPath};
   chmod 777 env.sh;
   chmod 777 ${execFileName} ;
   tr -d '\r' < ${toPath}${execFileName} > ${toPath}1${execFileName} ;
   tr -d '\r' < ${toPath}env.sh > ${toPath}1env.sh ;
   export jarPackageName=$jarPackageName;
   export jarVersion=$jarVersion;
   source  ${toPath}1env.sh ;
   bash ${toPath}1${execFileName}
   "
echo  -e "\n#####################exec docker build end ################################"



