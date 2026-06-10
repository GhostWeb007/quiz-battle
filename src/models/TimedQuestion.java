package models;


public interface TimedQuestion {

    int getTimeLimit();


    boolean answeredInTime(long elapsedMillis);
}
