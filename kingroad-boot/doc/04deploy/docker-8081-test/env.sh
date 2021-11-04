#http://121.43.182.221:8090/repository/maven-releases/com/sparkchain/spc-chain-core/1.0/spc-chain-core-1.0.jar
#第一次运行
#ssh-keygen
#ssh-copy-id -i ~/.ssh/id_rsa.pub sparkchain@10.1.12.200
#/c/Users/think/.ssh/id_rsa
#ssh-copy-id -i /c/Users/think/.ssh/id_rsa  sparkchain@118.31.65.25
#ssh-copy-id -i /c/Users/think/.ssh/id_rsa  sparkchain@118.31.38.181
#ssh-copy-id -i /c/Users/think/.ssh/id_rsa 121.43.182.221
#ssh-copy-id -i ~/.ssh/id_rsa.pub root@10.31.0.55
export startupFileName=startup.sh

#本地文件上传的服务器的ip及用户名
export adminIp=121.43.182.221
#密码采用免密的方式
export adminUser="root"


#在服务器建立这个文件夹，不能使用jarName,如果同一个jar，多次（多端口）部署就会有问题
export serverFolder=spc-chain-api-gateway-dev
#本机对应的文件夹
export folder=docker-8081-test

#docker镜像库的地址
export dockerHubAddr="10.31.0.45:5000"

#jar包库的地址
export jarRepoPre="http://10.31.0.45:8090/repository/maven-releases/com/sparkchain"

#jar包的名称 ,目前通过mvn取出其name和version
#jarPackageName="spc-chain-basev3-boot"
#jar包的版本，与maven的pom.xml中统一
#jarVersion="1.0"

#docker的名称，如果一台机器同一个jar多个docker，那么该名称不能使用jarPackage名
#dockerName=${jarPackage}-ms01-8083
export dockerName="${jarPackageName}"

#微服务的名称,如果同一个jar，多次（多端口）部署就会有问题,开了consul，其名称重复就会有问题
#MSNAME="${jarPackageName}-ms01-8083"
#MSNAME="${jarPackageName}"
export MS_NAMES="spc-chain-api-gateway"
export MS_SERVER_NAME="spc-chain-baas-api"
export MS_SERVER1_NAME="spc-chain-baas-assets-api"
#在那一台服务器上运行，该变量会写到spring boot配置文件，不然在docker中和consul之间的互通有问题
export RUN_SERVER_IPS="10.31.0.47"
#spring boot应用程序启用的HTTP端口
export HTTP_PORTS="8081"

#链接数据库是不需要用的
##################################
export DB_CONN_STR="jdbc:mysql://10.31.0.43:3306/spark_baas_side "
export DB_USERNAME="root"
export DB_PASSWORD="yuelian2018"
#########################################

export CONSUL_IP="10.31.0.44"
export CONSUL_PORT="8500"

#redis
#export REDIS_NODES="10.31.0.49:6379,10.31.0.50:6379"
export REDIS_IP="10.31.0.44"
export  REDIS_PORT="6380"

export REDIS1_IP="10.31.0.43"
export  REDIS1_PORT="6379"
#
#spring.redis.host={{REDIS_IP}}
#spring.redis.port={{REDIS_PORT}}
#view consul  114.55.124.153:8500

