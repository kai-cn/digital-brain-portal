#!/usr/bin/env bash
echo  -e "\n#####################编译JAR  start ################################"
cd ..;
cd ..;
cd ..;
rootDir=`pwd`
mvn package
cd doc/04deploy/build
sleep 1

jarPath="${rootDir}/target";

dockerName=frame-main
dockerVersion=3.0
dockerPath="172.17.17.38:5000/${dockerName}:${dockerVersion}"

cp ${jarPath}/mgicode-main-3.0.0.jar   mgicode-main-3.0.0.jar
echo "/usr/local/bin/docker build -t ${dockerPath}   $toPath   -f  Dockerfile"
/usr/local/bin/docker build -t ${dockerPath}   .
#-f  Dockerfile
/usr/local/bin/docker push  ${dockerPath}