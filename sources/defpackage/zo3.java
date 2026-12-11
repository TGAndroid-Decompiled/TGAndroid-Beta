package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
public final class zo3 {
    public final bp3 a;
    public final uo3 b;
    public final String c;
    public final vf d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public yo3 h;
    public int i;
    public final int j;
    public final int k;
    public String l;
    public int m;
    public boolean n;
    public volatile boolean o;
    public volatile boolean p;
    public volatile int q;
    public volatile String r;
    public dq3 s;

    public zo3(bp3 bp3Var, wo3 wo3Var, yo3 yo3Var, vf vfVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.l = "";
        this.q = -1;
        this.a = bp3Var;
        this.b = (uo3) wo3Var.b;
        this.c = (String) wo3Var.c;
        this.d = vfVar;
        if (yo3Var != null && !TextUtils.isEmpty(yo3Var.a)) {
            sb.append(yo3Var.a);
            int[] iArr = yo3Var.b;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                i = ah4.g(iArr[i], i, 1, this.f);
            }
            this.g = yo3Var.b;
            this.h = yo3Var;
            this.q = yo3Var.c;
        }
        this.j = this.e.length();
        this.k = this.f.size();
    }

    public final void a(java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zo3.a(java.lang.String):void");
    }

    public final void b(final Runnable runnable) {
        final String sb = this.e.toString();
        final String str = this.l;
        final boolean z = this.n;
        final int i = this.m;
        final int max = Math.max(0, this.q);
        final String q = DictationAsr.q(sb, str, z);
        int size = this.f.size();
        final int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) this.f.get(i2)).intValue();
        }
        am.f3(new Runnable() {
            @Override
            public final void run() {
                int length;
                String str2;
                zo3 zo3Var = zo3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str3 = q;
                String str4 = sb;
                String str5 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (!zo3Var.p) {
                    zo3Var.g = iArr2;
                    if (i3 > 0 && !str3.isEmpty()) {
                        zo3Var.h = new yo3(i3, str3, iArr2);
                    }
                    vf vfVar = zo3Var.d;
                    lq3 lq3Var = (lq3) vfVar.c;
                    int i5 = vfVar.b;
                    wo3 wo3Var = (wo3) vfVar.d;
                    if (!lq3Var.i && i5 == lq3Var.s) {
                        String q2 = DictationAsr.q(str4, str5, z2);
                        lq3Var.r = q2;
                        if (!q2.trim().isEmpty()) {
                            zo3 zo3Var2 = lq3Var.o;
                            if (zo3Var2 != null) {
                                str2 = zo3Var2.r;
                            } else {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = wo3Var.t();
                            }
                            lq3Var.m(str2);
                        }
                        if (i4 <= 0) {
                            length = str4.length();
                        } else {
                            length = DictationAsr.q(str4, str5.substring(0, i4), z2).length();
                        }
                        if (!lq3Var.h) {
                            lq3Var.d.j(length, lq3Var.r);
                        }
                    }
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }
        });
    }
}
