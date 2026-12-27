package defpackage;

import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.util.Size;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.s;
public final class y47 implements Runnable {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;

    public y47(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y47.a():void");
    }

    private final void b() {
        int intValue;
        int intValue2;
        uu9 uu9Var = (uu9) this.b;
        d65 d65Var = (d65) this.d;
        uu9Var.getClass();
        ArrayList arrayList = new ArrayList();
        ju9 ju9Var = uu9Var.d;
        int i = 0;
        if (this.c) {
            ArrayList arrayList2 = ju9Var.i;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj;
                z55 z55Var = new z55();
                int i2 = stargiftattributebackdrop.backdrop_id;
                z55Var.a = i2;
                z55Var.b = stargiftattributebackdrop.name;
                z55Var.f = stargiftattributebackdrop;
                Integer num = (Integer) ju9Var.p.get(Integer.valueOf(i2));
                if (num == null) {
                    intValue2 = -1;
                } else {
                    intValue2 = num.intValue();
                }
                z55Var.c = intValue2;
                arrayList.add(z55Var);
            }
        } else {
            ArrayList arrayList3 = ju9Var.j;
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj2;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null) {
                    z55 z55Var2 = new z55();
                    long j = document.id;
                    z55Var2.a = j;
                    z55Var2.b = stargiftattributepattern.name;
                    z55Var2.e = document;
                    Integer num2 = (Integer) ju9Var.q.get(Long.valueOf(j));
                    if (num2 == null) {
                        intValue = -1;
                    } else {
                        intValue = num2.intValue();
                    }
                    z55Var2.c = intValue;
                    arrayList.add(z55Var2);
                }
            }
        }
        d65Var.D0(arrayList);
    }

    private final void c() {
        uz9 uz9Var = (uz9) this.b;
        c3a c3aVar = (c3a) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        e3a e3aVar = c3aVar.w;
        Iterator it = c3aVar.L.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            f3a m = e3aVar.m(pagetablecell);
            boolean z3 = true;
            if (m != null) {
                if (m.b != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m.a.getText());
                    if (spannableStringBuilder.length() <= 0 || (r3a.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                        z3 = false;
                    }
                    qmd.l(m.b, z2);
                    if (!z) {
                        if (spannableStringBuilder.length() > 0) {
                            r3a.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                        }
                    } else if (z3) {
                        r3a.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                    qmd.d(m.b, spannableStringBuilder);
                    m.b(m.b);
                }
            } else {
                boolean z4 = true;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qmd.h(pagetablecell));
                if (spannableStringBuilder2.length() <= 0 || (r3a.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) == 0) {
                    z4 = false;
                }
                qmd.l(pagetablecell, z2);
                if (!z) {
                    if (spannableStringBuilder2.length() > 0) {
                        r3a.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                    }
                } else if (z4) {
                    r3a.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                }
                qmd.d(pagetablecell, spannableStringBuilder2);
            }
        }
        e3aVar.invalidate();
        cz9 cz9Var = c3aVar.I;
        if (cz9Var != null && c3aVar.a != null) {
            cz9Var.a();
        }
        uz9Var.R2();
    }

    private final void d() {
        Size size;
        int i;
        boolean z;
        m5a m5aVar = (m5a) this.b;
        boolean z2 = this.c;
        m4a m4aVar = (m4a) this.d;
        if (!m5aVar.p) {
            return;
        }
        if (!m5aVar.l0 && z2 != m5aVar.P && m5aVar.Y0 && m5aVar.O0 && m5aVar.M0 > 0 && m5aVar.P0 > 0) {
            m5aVar.O0 = false;
            m5aVar.d0 = SystemClock.elapsedRealtimeNanos();
            m5aVar.i0 = m5aVar.P;
        }
        m5aVar.P = z2;
        if (z2) {
            size = m5aVar.m;
        } else {
            size = m5aVar.l;
        }
        m5aVar.k = size;
        if (z2) {
            i = m5aVar.v;
        } else {
            i = m5aVar.u;
        }
        m5aVar.t = i;
        if (z2) {
            z = m5aVar.y;
        } else {
            z = m5aVar.x;
        }
        m5aVar.w = z;
        v5a v5aVar = m5aVar.X;
        if (v5aVar != null) {
            v5aVar.D(size, i);
        }
        m5aVar.t0 = -1L;
        m5aVar.a1 = m4aVar;
        z4a z4aVar = m5aVar.s;
        z4aVar.b("GL dual input selected: input=" + (z2 ? 1 : 0));
    }

    private final void e() {
        long cameraFlipElapsedMs;
        t4a t4aVar = (t4a) this.d;
        y6a y6aVar = (y6a) ((qs8) this.b).b;
        if (!y6aVar.r()) {
            r6a r6aVar = t4aVar.a;
            t6a t6aVar = t4aVar.c;
            s6a s6aVar = t4aVar.b;
            y6aVar.v = r6aVar;
            y6aVar.w = s6aVar;
            y6aVar.x = t6aVar;
            y6aVar.y = t4aVar.e;
            y6aVar.h0 = t4aVar.f;
            y6aVar.I();
            y6aVar.u();
            z4a z4aVar = y6aVar.o;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(r6aVar);
            sb.append(", mode=");
            sb.append(s6aVar);
            sb.append(", recording=");
            sb.append(t4aVar.d);
            sb.append(", fps=");
            sb.append((int) t6aVar.a);
            sb.append(", maxZoom=");
            sb.append(y6aVar.y);
            sb.append(", flash=");
            sb.append(de9.z(y6aVar.m0));
            sb.append(", switch=");
            boolean z = this.c;
            sb.append(z);
            z4aVar.b(sb.toString());
            if (!z && !y6aVar.D) {
                return;
            }
            y6aVar.D = false;
            if (y6aVar.A && y6aVar.l0 == 3 && y6aVar.m0 != 1) {
                y6aVar.z = true;
                y6aVar.a();
            }
            y6aVar.A = false;
            s sVar = (s) y6aVar.d.b;
            sVar.t0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(r6aVar);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            mk4.b(sb2.toString());
            sVar.B();
            y6aVar.v();
        }
    }

    private final void f() {
        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent;
        c4b c4bVar = (c4b) this.b;
        boolean z = this.c;
        xd7 xd7Var = (xd7) this.d;
        e4b e4bVar = c4bVar.R;
        if (z) {
            inputsimbinddiagnosticevent = c4bVar.j("logout");
        } else {
            inputsimbinddiagnosticevent = null;
        }
        if (!z) {
            e4bVar.b();
            xd7Var.run();
            return;
        }
        e4bVar.g = true;
        e4bVar.d(inputsimbinddiagnosticevent);
        kta ktaVar = new kta(e4bVar, new boolean[1], xd7Var, (byte) 9);
        if (ConnectionsManager.getInstance(e4bVar.a).getCurrentTime() >= e4bVar.f && e4bVar.k(ktaVar)) {
            Utilities.d.c(ktaVar, 5000L);
        } else {
            ktaVar.run();
        }
    }

    private final void g() {
        c4b c4bVar = (c4b) this.b;
        c4bVar.J = null;
        c4bVar.d((String) this.d, this.c);
    }

    private final void h() {
        ((jhe) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void i() {
        ((b55) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y47.run():void");
    }

    public y47(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
