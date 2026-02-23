#!/bin/sh

cd "$(dirname "$0")/.."
java -cp ./db/hsqldb.jar org.hsqldb.util.DatabaseManagerSwing --url jdbc:hsqldb:hsql://localhost/workdb

