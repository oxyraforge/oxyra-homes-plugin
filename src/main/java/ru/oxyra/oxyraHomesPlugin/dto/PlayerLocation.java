package ru.oxyra.oxyraHomesPlugin.dto;

public class PlayerLocation {

    private String playerName;
    private int x;
    private int y;
    private int z;

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getZ() {
        return z;
    }

    public void setZ(int z) {
        this.z = z;
    }

    public PlayerLocation(String playerName, int x, int y, int z) {
        this.playerName = playerName;
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public PlayerLocation() {

    }

    @Override
    public String toString() {
        return "PlayerLocation{" +
                "playerName='" + playerName + '\'' +
                ", x=" + x +
                ", y=" + y +
                ", z=" + z +
                '}';
    }
}
