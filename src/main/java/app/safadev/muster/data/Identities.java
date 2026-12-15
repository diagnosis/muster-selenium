package app.safadev.muster.data;

import app.safadev.muster.api.Types;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

public class Identities {

    private static final AtomicInteger SEQ = new AtomicInteger();
    public static final String COMMON_PASS = "Passw0rd!123";
    public static final String HOST = "test.dev";
    private static final List<String> ADJ = List.of("brisk","sunny", "quite", "amber", "swift", "rustic", "clever", "stormy");
    private static final List<String> NOUN = List.of("otter", "falcon", "cedar", "harbor", "lark", "meadow", "pebble", "summit");

    private Identities() {
    }

    private static String pick(List<String> list){
        int i = ThreadLocalRandom.current().nextInt(list.size());
        return list.get(i);
    }

    public static String tag(){
        int n = SEQ.getAndIncrement() % 1296;
        String s = Integer.toString(n, 36);
        String padded = String.format("%2s", s).replace(' ', '0');

        var rand = ThreadLocalRandom.current().nextInt(36 * 36 * 36);
        String randStr = Integer.toString(rand, 36);
        String randPadded = String.format("%3s", randStr).replace(' ', '0');
        return padded+randPadded;
    }
    public static Types.RegisterInput unique(){
        Types.Experience[] all = Types.Experience.values();
        var index = ThreadLocalRandom.current().nextInt(all.length);
        Types.Experience experience = all[index];

        var adj = pick(ADJ);
        var noun = pick(NOUN);
        var tag = tag();

        var name = String.format("%s %s %s", capitalize(adj), capitalize(noun), tag);
        var email = String.format("%s.%s.%s@%s", adj.toLowerCase(), noun.toLowerCase(),tag, HOST);

        return new Types.RegisterInput(name, email, COMMON_PASS, experience);
    }
    private static String capitalize(String s){
        return s.substring(0,1).toUpperCase()+s.substring(1);
    }


}
