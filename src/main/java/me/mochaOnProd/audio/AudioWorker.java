package me.mochaOnProd.audio;

import javax.sound.sampled.*;

public class AudioWorker {

    public AudioWorker() throws LineUnavailableException {
        boolean running;
        AudioFormat fmt = new AudioFormat(44100, 16, 1, true, false);
        TargetDataLine mic = AudioSystem.getTargetDataLine(fmt);
        SourceDataLine spk = AudioSystem.getSourceDataLine(fmt);
        int bufBytes = 48000 / 50 * 2; //20ms of mono 16-bit = 1920 bytes
        mic.open(fmt, bufBytes * 4);
        spk.open(fmt, bufBytes * 4);
        mic.start();
        spk.start();
        running = true;

        byte[] buf = new byte[bufBytes];
        while (running) {
            int n = mic.read(buf, 0, buf.length);
            spk.write(buf, 0, n);
        }
    }
}
