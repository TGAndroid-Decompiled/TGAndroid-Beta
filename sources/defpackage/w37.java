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
public final class w37 implements Runnable {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;

    public w37(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = z;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w37.a():void");
    }

    private final void b() {
        int intValue;
        int intValue2;
        it9 it9Var = (it9) this.b;
        c55 c55Var = (c55) this.d;
        it9Var.getClass();
        ArrayList arrayList = new ArrayList();
        ys9 ys9Var = it9Var.d;
        int i = 0;
        if (this.c) {
            ArrayList arrayList2 = ys9Var.i;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj;
                y45 y45Var = new y45();
                int i2 = stargiftattributebackdrop.backdrop_id;
                y45Var.a = i2;
                y45Var.b = stargiftattributebackdrop.name;
                y45Var.e = stargiftattributebackdrop;
                Integer num = (Integer) ys9Var.p.get(Integer.valueOf(i2));
                if (num == null) {
                    intValue2 = -1;
                } else {
                    intValue2 = num.intValue();
                }
                y45Var.c = intValue2;
                arrayList.add(y45Var);
            }
        } else {
            ArrayList arrayList3 = ys9Var.j;
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj2;
                TLRPC.Document document = stargiftattributepattern.document;
                if (document != null) {
                    y45 y45Var2 = new y45();
                    long j = document.id;
                    y45Var2.a = j;
                    y45Var2.b = stargiftattributepattern.name;
                    y45Var2.d = document;
                    Integer num2 = (Integer) ys9Var.q.get(Long.valueOf(j));
                    if (num2 == null) {
                        intValue = -1;
                    } else {
                        intValue = num2.intValue();
                    }
                    y45Var2.c = intValue;
                    arrayList.add(y45Var2);
                }
            }
        }
        c55Var.D0(arrayList);
    }

    private final void c() {
        ky9 ky9Var = (ky9) this.b;
        t1a t1aVar = (t1a) this.d;
        boolean z = this.c;
        boolean z2 = !z;
        v1a v1aVar = t1aVar.w;
        Iterator it = t1aVar.L.iterator();
        while (it.hasNext()) {
            TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) it.next();
            w1a m = v1aVar.m(pagetablecell);
            boolean z3 = true;
            if (m != null) {
                if (m.b != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m.a.getText());
                    if (spannableStringBuilder.length() <= 0 || (i2a.q(0, spannableStringBuilder.length(), spannableStringBuilder) & 1) == 0) {
                        z3 = false;
                    }
                    k1c.l(m.b, z2);
                    if (!z) {
                        if (spannableStringBuilder.length() > 0) {
                            i2a.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, true, null);
                        }
                    } else if (z3) {
                        i2a.o(spannableStringBuilder, 0, spannableStringBuilder.length(), 1, false, null);
                    }
                    k1c.d(m.b, spannableStringBuilder);
                    m.b(m.b);
                }
            } else {
                boolean z4 = true;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(k1c.h(pagetablecell));
                if (spannableStringBuilder2.length() <= 0 || (i2a.q(0, spannableStringBuilder2.length(), spannableStringBuilder2) & 1) == 0) {
                    z4 = false;
                }
                k1c.l(pagetablecell, z2);
                if (!z) {
                    if (spannableStringBuilder2.length() > 0) {
                        i2a.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, true, null);
                    }
                } else if (z4) {
                    i2a.o(spannableStringBuilder2, 0, spannableStringBuilder2.length(), 1, false, null);
                }
                k1c.d(pagetablecell, spannableStringBuilder2);
            }
        }
        v1aVar.invalidate();
        rx9 rx9Var = t1aVar.I;
        if (rx9Var != null && t1aVar.a != null) {
            rx9Var.a();
        }
        ky9Var.P2();
    }

    private final void d() {
        Size size;
        int i;
        boolean z;
        g4a g4aVar = (g4a) this.b;
        boolean z2 = this.c;
        e3a e3aVar = (e3a) this.d;
        if (!g4aVar.p) {
            return;
        }
        if (!g4aVar.l0 && z2 != g4aVar.P && g4aVar.Y0 && g4aVar.O0 && g4aVar.M0 > 0 && g4aVar.P0 > 0) {
            g4aVar.O0 = false;
            g4aVar.d0 = SystemClock.elapsedRealtimeNanos();
            g4aVar.i0 = g4aVar.P;
        }
        g4aVar.P = z2;
        if (z2) {
            size = g4aVar.m;
        } else {
            size = g4aVar.l;
        }
        g4aVar.k = size;
        if (z2) {
            i = g4aVar.v;
        } else {
            i = g4aVar.u;
        }
        g4aVar.t = i;
        if (z2) {
            z = g4aVar.y;
        } else {
            z = g4aVar.x;
        }
        g4aVar.w = z;
        p4a p4aVar = g4aVar.X;
        if (p4aVar != null) {
            p4aVar.D(size, i);
        }
        g4aVar.t0 = -1L;
        g4aVar.a1 = e3aVar;
        r3a r3aVar = g4aVar.s;
        r3aVar.b("GL dual input selected: input=" + (z2 ? 1 : 0));
    }

    private final void e() {
        long cameraFlipElapsedMs;
        l3a l3aVar = (l3a) this.d;
        r5a r5aVar = (r5a) ((pf9) this.b).b;
        if (!r5aVar.q()) {
            k5a k5aVar = l3aVar.a;
            m5a m5aVar = l3aVar.c;
            l5a l5aVar = l3aVar.b;
            r5aVar.v = k5aVar;
            r5aVar.w = l5aVar;
            r5aVar.x = m5aVar;
            r5aVar.y = l3aVar.e;
            r5aVar.h0 = l3aVar.f;
            r5aVar.G();
            r5aVar.t();
            r3a r3aVar = r5aVar.o;
            StringBuilder sb = new StringBuilder("camera configured: facing=");
            sb.append(k5aVar);
            sb.append(", mode=");
            sb.append(l5aVar);
            sb.append(", recording=");
            sb.append(l3aVar.d);
            sb.append(", fps=");
            sb.append((int) m5aVar.a);
            sb.append(", maxZoom=");
            sb.append(r5aVar.y);
            sb.append(", flash=");
            sb.append(le9.z(r5aVar.l0));
            sb.append(", switch=");
            boolean z = this.c;
            sb.append(z);
            r3aVar.b(sb.toString());
            if (!z && !r5aVar.D) {
                return;
            }
            r5aVar.D = false;
            if (r5aVar.A && r5aVar.k0 == 3 && r5aVar.l0 != 1) {
                r5aVar.z = true;
                r5aVar.a();
            }
            r5aVar.A = false;
            s sVar = (s) r5aVar.d.a;
            sVar.t0 = true;
            StringBuilder sb2 = new StringBuilder("RoundVideo camera flip session ready: facing=");
            sb2.append(k5aVar);
            sb2.append(", elapsedMs=");
            cameraFlipElapsedMs = sVar.getCameraFlipElapsedMs();
            sb2.append(cameraFlipElapsedMs);
            pj4.b(sb2.toString());
            sVar.A();
            r5aVar.u();
        }
    }

    private final void f() {
        TL_account.inputSimBindDiagnosticEvent inputsimbinddiagnosticevent;
        q2b q2bVar = (q2b) this.b;
        boolean z = this.c;
        kg7 kg7Var = (kg7) this.d;
        s2b s2bVar = q2bVar.a;
        if (z) {
            inputsimbinddiagnosticevent = q2bVar.a("logout");
        } else {
            inputsimbinddiagnosticevent = null;
        }
        if (!z) {
            s2bVar.a();
            kg7Var.run();
            return;
        }
        s2bVar.g = true;
        s2bVar.c(inputsimbinddiagnosticevent);
        eza ezaVar = new eza(s2bVar, new boolean[1], kg7Var, (byte) 2);
        if (ConnectionsManager.getInstance(s2bVar.a).getCurrentTime() >= s2bVar.f && s2bVar.i(ezaVar)) {
            Utilities.d.c(ezaVar, 5000L);
        } else {
            ezaVar.run();
        }
    }

    private final void g() {
        ((rvc) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void h() {
        ((c45) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    private final void i() {
        ((ai2) this.b).a(Boolean.valueOf(this.c), (String) this.d);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w37.run():void");
    }

    public w37(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = z;
        this.d = obj2;
    }
}
