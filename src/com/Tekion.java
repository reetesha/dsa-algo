package com;


/*
Design a data structure and system to support a real-time leaderboard for a global,massive multiplayer online game.
The game has 100 million monthly active users (MAU) and 10 million daily active users (DAU).
The leaderboard needs to show the Top 100 players globally, instantly.

It must support two primary operations:
        1. **`update_score(player_id, score)`**: Called frequently, potentially millions of times per minute during peak hours.
        2. **`get_top_100()`**: Called very frequently by players checking the leaderboard. Must be extremely fast (e.g., < 50ms).
You also need to support a secondary operation:
    3. **`get_player_rank(player_id)`**: Show a player their _approximate_ rank (e.g., "You are in the top 1%").

100m - active users
10 m - Daily active users
Show - top
3 functions -
 1. update_score(player_id, score)
 2. get_top_100() -
 3. get_player_rank(player_id) - Show a player their _approximate_ rank (e.g., "You are in the top 1%").

hasMap - ( mapPlayerId, score_
*/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Tekion {
    class Player{
        int score;
        String playerId;
    }
    int capacity = Integer.MAX_VALUE;

    HashMap<String, Integer> realTimeLeaderBoard = new HashMap<>();

    List<Player> playerRanking = new ArrayList<>(capacity);

    HashMap<Integer, String> bucket = new HashMap<>();
    Tekion(){
        bucket.put(1, "1%");
        bucket.put(2, "1%");
        bucket.put(3, "1%");
        bucket.put(4, "1%");
    }
    void ranking(){
       //Logic to sort the array for all the players
        //Arrays.sort(playerRanking);

    }

    void update_score(String player_id, int score){
        //1. Update the score
        realTimeLeaderBoard.put(player_id, score);

        //update the ranking list once the scrore is updated,
        Player player = new Player();
        player.playerId= player_id;
        player.score= score;

        playerRanking.add(player);

    }

    //Show a player their _approximate_ rank (e.g., "You are in the top 1%").
    String get_player_rank(int player_id){

        //1. get the score from map -
        int playerScore = realTimeLeaderBoard.get(player_id);
        //2. calculate player percentile
        String percentile = bucket.get(1);
        //create bucket 1%, 5%, 10%, 50+
        //Return the percentile

        return "You are in the top "+ percentile;
    }

    List<Player> get_top_100(){
        List<Player> result= new ArrayList<>();

        for(int top=0;top <100;top++){
            result.add(playerRanking.get(top));
        }
        return result;
    }
    public static void main(String arg[]){
        Tekion tekion = new Tekion();
        //1.
        tekion.update_score("123", 1122);

        //2.
        tekion.get_top_100();

        //3, get_player_rank API
        tekion.get_player_rank(123);



    }
}



/*
Player
        score
update (player , Id)

*/




