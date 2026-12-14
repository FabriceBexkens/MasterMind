package basisProgamemeren1;

import java.util.Random;

public class RandomizerCodeMasterMind {
	public String[] Randomizer(String[] pinKleuren) {
        Random random = new Random();
        String[] randomCode = new String[4];

        for (int i = 0; i < 4; i++) {
            randomCode[i] = pinKleuren[random.nextInt(pinKleuren.length)];
        }

        return randomCode;
    }
}

