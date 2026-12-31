package defpackage;

import android.view.View;
import java.util.ArrayList;
public final class yh3 implements yjf {
    public final byte a;
    public final int b;

    public yh3(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    @Override
    public final void a(Object obj) {
        ArrayList<gwb> arrayList;
        byte b = this.a;
        int i = this.b;
        switch (b) {
            case 0:
                ii3 ii3Var = (ii3) ((View) obj);
                ii3Var.invalidate();
                ii3Var.H.setTextColor(i);
                return;
            default:
                pmd pmdVar = (pmd) obj;
                if (pmdVar != null && (arrayList = pmdVar.groups) != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        gwb gwbVar = arrayList.get(i2);
                        i2++;
                        en.g(i).b(gwbVar.icon_emoji_id, null);
                    }
                    return;
                }
                return;
        }
    }
}
