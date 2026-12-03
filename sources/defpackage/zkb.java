package defpackage;

import android.text.StaticLayout;
import java.util.ArrayList;
public final class zkb {
    public final rtb a;
    public StaticLayout b;
    public final ArrayList c = new ArrayList(2);
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    public zkb(rtb rtbVar) {
        this.a = rtbVar;
    }

    public static void b(StringBuilder sb, int i, boolean z) {
        if (sb.length() > 0) {
            if (z) {
                sb.append(' ');
                sb.append(of6.M0(2131743984, null));
                sb.append(' ');
            } else {
                sb.append(", ");
            }
        }
        sb.append(of6.M0(i, null));
    }

    public final void a(defpackage.s87 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zkb.a(s87):void");
    }
}
