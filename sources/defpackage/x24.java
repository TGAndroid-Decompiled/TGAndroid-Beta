package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class x24 implements wr5 {
    public xle a;
    public TLRPC.TL_theme b;
    public ezb c;
    public int d;
    public int e = -1;
    public SparseIntArray f;
    public String g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;

    public final long a() {
        TLRPC.TL_theme tL_theme = this.b;
        if (tL_theme != null) {
            return tL_theme.id;
        }
        ezb ezbVar = this.c;
        if (ezbVar != null) {
            return ezbVar.gift.gift_id;
        }
        return 0L;
    }

    public final avc b(int i) {
        ArrayList<avc> arrayList;
        TLRPC.TL_theme tL_theme = this.b;
        if (tL_theme != null) {
            arrayList = tL_theme.settings;
        } else {
            ezb ezbVar = this.c;
            if (ezbVar != null) {
                arrayList = ezbVar.theme_settings;
            }
            return null;
        }
        if (arrayList != null && i >= 0 && arrayList.size() > i) {
            return arrayList.get(i);
        }
        return null;
    }
}
