#! /bin/bash

git clone https://github.com/TrueRule/v_rule-core.git

cd v_rule-core
git pull origin main

mvn clean install -e -U -Dmaven.test.skip=true -P$1

mv target/v_rule-core.jar /data/v_rule-core/
mv sh/build.sh /data/v_rule-core/sh/
mv sh/app_operate.sh /data/v_rule-core/sh/
chmod +x /data/v_rule-core/sh/build.sh
chmod +x /data/v_rule-core/sh/app_operate.sh

rm -rf /data/v_rule-core/sh/v_rule-core