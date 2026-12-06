package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
public final class xo3 {
    public final zo3 a;
    public final so3 b;
    public final String c;
    public final qf d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public wo3 h;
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
    public bq3 s;

    public xo3(zo3 zo3Var, uo3 uo3Var, wo3 wo3Var, qf qfVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.l = "";
        this.q = -1;
        this.a = zo3Var;
        this.b = (so3) uo3Var.b;
        this.c = (String) uo3Var.c;
        this.d = qfVar;
        if (wo3Var != null && !TextUtils.isEmpty(wo3Var.a)) {
            sb.append(wo3Var.a);
            int[] iArr = wo3Var.b;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                i = xg4.g(iArr[i], i, 1, this.f);
            }
            this.g = wo3Var.b;
            this.h = wo3Var;
            this.q = wo3Var.c;
        }
        this.j = this.e.length();
        this.k = this.f.size();
    }

    public final void a(java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xo3.a(java.lang.String):void");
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
        ul.e3(new Runnable() {
            @Override
            public final void run() {
                int length;
                String str2;
                xo3 xo3Var = xo3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str3 = q;
                String str4 = sb;
                String str5 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (!xo3Var.p) {
                    xo3Var.g = iArr2;
                    if (i3 > 0 && !str3.isEmpty()) {
                        xo3Var.h = new wo3(i3, str3, iArr2);
                    }
                    qf qfVar = xo3Var.d;
                    jq3 jq3Var = (jq3) qfVar.c;
                    int i5 = qfVar.b;
                    uo3 uo3Var = (uo3) qfVar.d;
                    if (!jq3Var.i && i5 == jq3Var.s) {
                        String q2 = DictationAsr.q(str4, str5, z2);
                        jq3Var.r = q2;
                        if (!q2.trim().isEmpty()) {
                            xo3 xo3Var2 = jq3Var.o;
                            if (xo3Var2 != null) {
                                str2 = xo3Var2.r;
                            } else {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = uo3Var.t();
                            }
                            jq3Var.m(str2);
                        }
                        if (i4 <= 0) {
                            length = str4.length();
                        } else {
                            length = DictationAsr.q(str4, str5.substring(0, i4), z2).length();
                        }
                        if (!jq3Var.h) {
                            jq3Var.d.g(length, jq3Var.r);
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
