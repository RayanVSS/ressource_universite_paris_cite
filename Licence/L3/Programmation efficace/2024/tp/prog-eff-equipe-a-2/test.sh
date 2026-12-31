#!/bin/bash

if [ -z "$1" ]; then
    echo "manque le répertoire des tests"
    exit 1
fi

DIRECTORY=$1
AFFICHE_PRINT="0"

if [ "$1" == "-p" ]; then 
    if [ -z "$2" ]; then
        echo "manque le répertoire des tests"
        exit 1
    fi
    DIRECTORY=$2
    AFFICHE_PRINT="1"
fi


for s_dir in "$DIRECTORY"/*/; do
    for f_in in "$s_dir"*.in; do
        if [ ! -f "${f_in%.in}.ans" ]; then
            echo "Fichier ${f_in%.in}.ans manquant"
            echo "----------------"
            continue
        fi
        t=$( { time python3 "$DIRECTORY"/main.py "$f_in" > /dev/null; } 2>&1 | grep real | awk '{print $2}' )
        if [ "$AFFICHE_PRINT" == "1" ] ; then
            python3 "$DIRECTORY"/main.py "$f_in";
        fi

        
        f_out="${f_in%.in}.out"
        if python3 config/compare.py "$f_out" "${f_in%.in}.ans" > /dev/null; then
            echo "Test réussi pour $f_in"
        else
            echo "Test raté pour $f_in"
            echo "Différence entre $f_out et ${f_in%.in}.ans"
            diff -u --color=always "$f_out" "${f_in%.in}.ans"
        fi
        echo "Temps d'exécution: $t"
        echo "----------------"
    done

done
