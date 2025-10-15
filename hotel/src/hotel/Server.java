/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hotel;

/**
 *
 * @author Legion
 */
public class Server {

    private Client client;
    private int id;
    private int stopTime = -1;
    private double meanServiceTime;
    private ExpRandom random;

    public Server(int id, double meanServiceTime) {
        this.id = id;
        this.meanServiceTime = meanServiceTime;
        this.random = new ExpRandom(meanServiceTime);
    }

    public double getMeanServiceTime() {
        return meanServiceTime;
    }

    public int getStopTime() {
        return stopTime;
    }

    public boolean isIdle() {
        return client == null;
    }

    public void startServing(Client client, int time) {
        this.client = client;
        this.client.setStartTime(time);
        this.stopTime = time + random.nextInt();
        System.out.println(this.client + "Start serving client at time " + time);
    }

    public void stopServing(int time) {
        System.out.println(this.client + "Stop serving client at time " + time);
    }

    @Override
    public String toString() {
        return "Server " + "ABCDEFGHIJKLMNOPQRSTUVWXYZ".charAt(id);
    }

    public class ExpRandom extends java.util.Random {

        private double mean;

        public ExpRandom(double mean) {
            this.mean = mean;
        }

        @Override
        public double nextDouble() {
            return -mean * Math.log(1 - Math.random());
        }

        @Override
        public int nextInt() {
            return (int) Math.ceil(nextDouble());
        }
    }
}
