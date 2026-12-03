package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class xaa implements Runnable {
    public final byte a;
    public final CharSequence b;
    public final k5 c;
    public final long d;
    public final long e;
    public final boolean f;
    public final int h;
    public final int n;

    public xaa(CharSequence charSequence, k5 k5Var, long j, long j2, boolean z, int i, int i2, byte b) {
        this.a = b;
        this.b = charSequence;
        this.c = k5Var;
        this.d = j;
        this.e = j2;
        this.f = z;
        this.h = i;
        this.n = i2;
    }

    @Override
    public final void run() {
        u87 u87Var;
        TLRPC.TL_forumTopic f;
        TLRPC.Message message;
        switch (this.a) {
            case 0:
                CharSequence charSequence = this.b;
                k5 k5Var = this.c;
                long j = this.d;
                long j2 = this.e;
                boolean z = this.f;
                int i = this.h;
                int i2 = this.n;
                CharSequence G = dda.G(charSequence);
                int i3 = k5Var.a;
                int t1 = ah7.s1(i3).t1();
                if (G != null && G.length() != 0) {
                    int ceil = (int) Math.ceil(G.length() / t1);
                    char c = 0;
                    int i4 = 1;
                    if (j != 0 && (f = ah7.s1(i3).j4.f(-j2, j)) != null && (message = f.topicStartMessage) != null) {
                        u87Var = new u87(i3, message, false, false);
                        u87Var.p = true;
                    } else {
                        u87Var = null;
                    }
                    int i5 = 0;
                    while (i5 < ceil) {
                        int i6 = i5 + 1;
                        CharSequence[] charSequenceArr = new CharSequence[i4];
                        charSequenceArr[c] = G.subSequence(i5 * t1, Math.min(i6 * t1, G.length()));
                        ArrayList Y = iw6.d0(i3).Y(charSequenceArr, i4, i4);
                        int i7 = i;
                        char c2 = c;
                        boolean z2 = i4;
                        int i8 = ceil;
                        CharSequence charSequence2 = G;
                        int i9 = i2;
                        int i10 = t1;
                        u87 u87Var2 = u87Var;
                        bda b = bda.b(charSequenceArr[c].toString(), j2, u87Var2, u87Var, null, true, null, null, null, z, i7, i9, null, false);
                        b.w = Y;
                        if (i5 == 0) {
                            b.O = 0L;
                        }
                        dda.B(i3).q0(b);
                        G = charSequence2;
                        u87Var = u87Var2;
                        i = i7;
                        i2 = i9;
                        i5 = i6;
                        t1 = i10;
                        c = c2;
                        i4 = z2;
                        ceil = i8;
                    }
                    return;
                }
                return;
            case 1:
                Utilities.d.b(new xaa(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 2));
                return;
            default:
                pl.e3(new xaa(this.b, this.c, this.d, this.e, this.f, this.h, this.n, (byte) 0));
                return;
        }
    }
}
