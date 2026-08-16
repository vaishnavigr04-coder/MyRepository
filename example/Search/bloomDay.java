package org.example.Search;

import java.util.Arrays;

public class bloomDay {
    //m-> number of bouquets;
    //n->number of flowers;
    //boolDay->array that has blooming day of each flower;
    //i->each flower;
    //k->number of flower to make bouquets;
    //bloomDay = [1,1,3,2,1,1,2,3,1,1,3,2]; [1,2,3,4,5,6,7,8,9]
    //Days = number of days to make m bouquets?;
    //k = 3;
    //n = 12;
    //m = 2;
    //bloomDay[1] = 1;
    public int  BloomDay(int[] bloomDay,int numberOfBouquets,int numberOfFlowers) {
        Arrays.sort(bloomDay);

        int days = 0;

        if(bloomDay.length<(numberOfFlowers*numberOfBouquets)){
            for (int i : bloomDay) {
                days += i;
            }
            int remainingFlowers = (numberOfFlowers*numberOfBouquets) - bloomDay.length;
            int day = 0;
            while(remainingFlowers<=numberOfFlowers*numberOfBouquets){

                days+=bloomDay[day];
                day++;
                remainingFlowers--;
            }
        }else {

            if (numberOfBouquets == 1) {
                return bloomDay[0];
            } else {
                for (int i = 0; i < (numberOfFlowers * numberOfBouquets); i++) {
                    days += bloomDay[i];
                }
            }
        }
        return days;
    }
    }


