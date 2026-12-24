package defpackage;

import android.util.Base64;
import java.util.ArrayList;
import java.util.List;
public abstract class ybd {
    public static final y06 a = new y06(new int[]{0, 2, 1}, 3);
    public static final y06 b = new y06(new int[]{0, 2, 1, 3, 4}, 5);
    public static final y06 c = new y06(new int[]{0, 2, 1, 5, 3, 4}, 6);
    public static final y06 d = y06.c(2, 1, 6, 5, 3, 4);
    public static final y06 e = y06.c(2, 1, 7, 5, 6, 3, 4);

    public static qt7 a(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String str2 = ayc.a;
            String[] split = str.split("=", 2);
            if (split.length != 2) {
                j3e.g("VorbisUtil", "Failed to parse Vorbis comment: ".concat(str));
            } else if (split[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(pu8.d(new ye8(Base64.decode(split[1], 0))));
                } catch (RuntimeException e2) {
                    j3e.h("VorbisUtil", "Failed to parse vorbis picture", e2);
                }
            } else {
                arrayList.add(new vbd(split[0], split[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new qt7(arrayList);
    }
}
