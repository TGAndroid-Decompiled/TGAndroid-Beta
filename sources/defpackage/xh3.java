package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Collection;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class xh3 extends d01 {
    public int A2;
    public o4f R1;
    public final tub S1;
    public final tub T1;
    public final boolean U1;
    public final ArrayList V1;
    public final long W1;
    public final int X1;
    public final int Y1;
    public final Runnable Z1;
    public boolean a2;
    public final boolean b2;
    public final wh3 c2;
    public final wh3 d2;
    public final wh3 e2;
    public final wh3 f2;
    public final boolean[] g2;
    public final boolean[] h2;
    public final boolean i2;
    public boolean j2;
    public final long k2;
    public a7d l2;
    public int[] m2;
    public boolean n2;
    public boolean o2;
    public final TLRPC.TL_chatBannedRights p2;
    public final TLRPC.TL_chatBannedRights q2;
    public final ArrayList r2;
    public boolean s2;
    public final boolean t2;
    public final boolean u2;
    public boolean v2;
    public boolean w2;
    public boolean x2;
    public boolean y2;
    public float z2;

    public xh3(org.telegram.ui.ActionBar.e r20, defpackage.tub r21, java.util.ArrayList r22, java.util.ArrayList r23, org.telegram.tgnet.TLRPC.ChannelParticipant[] r24, long r25, int r27, int r28, boolean r29, java.lang.Runnable r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xh3.<init>(org.telegram.ui.ActionBar.e, tub, java.util.ArrayList, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChannelParticipant[], long, int, int, boolean, java.lang.Runnable):void");
    }

    @Override
    public final boolean A0(View view, float f, float f2) {
        return !(view instanceof fn2);
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.a, this.q1.getClassGuid(), true, new ph3(this, (byte) 0), this.K0);
        this.R1 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        boolean[] zArr;
        if (this.u2) {
            if (this.w2) {
                return ki6.M0(2131751446, null);
            }
            if (this.x2) {
                return ki6.M0(2131751428, null);
            }
            return ki6.G(1, "DeleteReactionOptionsTitle", new Object[0]);
        }
        int[] iArr = new int[1];
        ArrayList arrayList = this.V1;
        if (arrayList != null) {
            i = arrayList.size();
        } else {
            i = 0;
        }
        iArr[0] = i;
        int[] iArr2 = this.m2;
        if (iArr2 != null && this.o2) {
            if (this.t2) {
                if (this.w2) {
                    for (int i2 : iArr2) {
                        iArr[0] = iArr[0] + i2;
                    }
                }
            } else {
                int i3 = 0;
                while (true) {
                    wh3 wh3Var = this.d2;
                    if (i3 >= wh3Var.g) {
                        break;
                    }
                    if (wh3Var.d[i3] && ((zArr = wh3Var.e) == null || zArr[i3])) {
                        TLObject tLObject = (TLObject) wh3Var.c.get(i3);
                        iArr[0] = iArr[0] + this.m2[i3];
                    }
                    i3++;
                }
            }
        }
        return ki6.G(iArr[0], "DeleteOptionsTitle", new Object[0]);
    }

    public final boolean U0() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.p2;
        if (tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_stickers && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions) {
            return true;
        }
        return false;
    }

    public final void V0(ArrayList arrayList, wh3 wh3Var) {
        boolean z;
        boolean e = wh3Var.e();
        int i = wh3Var.g;
        byte b = wh3Var.a;
        if (e) {
            boolean d = wh3Var.d();
            String str = wh3Var.b;
            boolean z2 = false;
            if (!d) {
                d3f A = d3f.A(b, str);
                if (wh3Var.i > 0) {
                    z2 = true;
                }
                A.N(z2);
                arrayList.add(A);
                return;
            }
            int i2 = wh3Var.i;
            if (i2 <= 0) {
                if (wh3Var.e != null) {
                    i2 = wh3Var.h;
                } else {
                    i2 = i;
                }
            }
            String valueOf = String.valueOf(i2);
            d3f d3fVar = new d3f(36);
            d3fVar.d = b;
            d3fVar.m = str;
            d3fVar.p = valueOf;
            if (wh3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            d3fVar.N(z);
            d3fVar.f = wh3Var.f;
            d3fVar.E = new gd1(this, wh3Var, (byte) 29);
            arrayList.add(d3fVar);
            if (!wh3Var.f) {
                for (int i3 = 0; i3 < i; i3++) {
                    boolean[] zArr = wh3Var.e;
                    if (zArr == null || zArr[i3]) {
                        d3f d3fVar2 = new d3f(37);
                        d3fVar2.d = (b << 24) | i3;
                        d3fVar2.H = (TLObject) wh3Var.c.get(i3);
                        d3fVar2.N(wh3Var.d[i3]);
                        d3fVar2.i = 1;
                        arrayList.add(d3fVar2);
                    }
                }
            }
        }
    }

    public final void W0(TLObject tLObject, p5c p5cVar, int i, int[] iArr) {
        if (tLObject instanceof qcd) {
            this.m2[i] = ((qcd) tLObject).count - ((int) Collection.EL.stream(this.V1).filter(new jn1(p5cVar, (byte) 2)).count());
        }
        int i2 = iArr[0] - 1;
        iArr[0] = i2;
        if (i2 == 0) {
            this.n2 = false;
            this.o2 = true;
            T0();
        }
    }

    public final void X0() {
        if (this.o2) {
            T0();
        } else if (!this.n2) {
            this.n2 = true;
            wh3 wh3Var = this.d2;
            int i = wh3Var.g;
            this.m2 = new int[i];
            int[] iArr = {i};
            for (int i2 = 0; i2 < wh3Var.g; i2++) {
                n2e n2eVar = new n2e();
                n2eVar.peer = gj7.o1(this.S1);
                n2eVar.q = "";
                p5c r1 = gj7.r1((TLObject) wh3Var.c.get(i2));
                n2eVar.from_id = r1;
                n2eVar.flags |= 1;
                n2eVar.filter = new bgc((byte) 2);
                n2eVar.limit = 1;
                ConnectionsManager.getInstance(this.a).sendRequest(n2eVar, new vi(this, r1, i2, iArr, (byte) 3));
            }
        }
    }

    @Override
    public final void Y() {
        Rect rect = nm.Q;
        kf9 kf9Var = this.m1;
        rect.set(0, 0, kf9Var.getMeasuredWidth(), kf9Var.getMeasuredHeight() - nm.M(34.0f));
        kf9Var.setClipBounds(rect);
    }

    public final void Y0() {
        boolean z;
        boolean z2;
        boolean z3 = this.a2;
        boolean z4 = false;
        wh3 wh3Var = this.f2;
        if (z3 && wh3Var.e()) {
            if (wh3Var.i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.y2 = z2;
        }
        if (this.a2 && wh3Var.e() && wh3Var.i == 0) {
            wh3Var.f();
        } else if (!this.a2 && wh3Var.e()) {
            boolean z5 = this.y2;
            if (wh3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z5 != z) {
                wh3Var.f();
            }
        }
        if (!this.a2 && wh3Var.e()) {
            if (wh3Var.i > 0) {
                z4 = true;
            }
            this.y2 = z4;
        }
    }

    public final void Z0(boolean z) {
        String str;
        boolean z2;
        int i;
        final byte b;
        wh3 wh3Var;
        boolean[] zArr;
        a7d a7dVar;
        int i2;
        boolean z3;
        CharSequence charSequence;
        long j = this.k2;
        boolean z4 = true;
        boolean z5 = false;
        if (z && this.j2 && (a7dVar = this.l2) != null && !a7dVar.creator_chat_ids.isEmpty()) {
            Context context = getContext();
            wie wieVar = this.K0;
            int i3 = this.a;
            ArrayList<Long> arrayList = this.l2.creator_chat_ids;
            rh3 rh3Var = new rh3(this, (byte) 6);
            qh3 qh3Var = new qh3(this, (byte) 0);
            Pattern pattern = qk.a;
            LinearLayout j2 = g59.j(context, 1);
            ze[] zeVarArr = new ze[1];
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, context);
            String M0 = ki6.M0(2131751878, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = nm.X2(ki6.G(arrayList.size(), "CommunityBanWarningMessage", fj3.r(i3, j)));
            alertDialog$Builder.j(ki6.M0(2131753683, null), new l0(qh3Var, (byte) 15));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            alertDialog$Builder.n(j2);
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Long l = arrayList.get(i4);
                i4++;
                Long l2 = l;
                ze zeVar2 = zeVar;
                long longValue = l2.longValue();
                tub O0 = gj7.w1(i3).O0(l2);
                vub P0 = gj7.w1(i3).P0(longValue);
                if (O0 == null) {
                    zeVar = zeVar2;
                } else {
                    u91 u91Var = new u91(wieVar, context, z4);
                    ((TextView) u91Var.c).setText(fj3.l(O0));
                    TextView textView = (TextView) u91Var.d;
                    if (P0 != null) {
                        i2 = size;
                        z3 = false;
                        charSequence = ki6.G(P0.participants_count, "Members", new Object[0]);
                    } else {
                        i2 = size;
                        z3 = false;
                        charSequence = null;
                    }
                    textView.setText(charSequence);
                    ((cg0) u91Var.b).g(O0, new sd0(O0));
                    u91Var.setBackground(aje.L0(z3));
                    u91Var.setOnClickListener(new uh(zeVarArr, rh3Var, longValue, (byte) 0));
                    j2.addView(u91Var, nqh.o(-1, -2));
                    zeVar = zeVar2;
                    z5 = z3;
                    z4 = true;
                    size = i2;
                }
            }
            ze zeVar3 = zeVar;
            zeVarArr[z5 ? 1 : 0] = zeVar3;
            zeVar3.show();
            TextView textView2 = (TextView) zeVar3.d(-1);
            if (textView2 != null) {
                cke.X(textView2, aje.k7, null);
                return;
            }
            return;
        }
        dismiss();
        Runnable runnable = this.Z1;
        if (runnable != null) {
            runnable.run();
        }
        wh3 wh3Var2 = this.c2;
        int i5 = wh3Var2.i;
        if (i5 > 0) {
            str = ki6.G(i5, "UsersReported", new Object[0]);
        } else {
            str = "";
        }
        wh3 wh3Var3 = this.f2;
        if (wh3Var3.i > 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat("\n");
            }
            boolean z6 = this.a2;
            int i6 = wh3Var3.i;
            if (z6) {
                str = str.concat(ki6.G(i6, "UsersRestricted", new Object[0]));
            } else {
                str = str.concat(ki6.G(i6, "UsersBanned", new Object[0]));
            }
        }
        boolean z7 = this.u2;
        if (z7 && !this.w2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wh3Var3.i > 0) {
            i = 2131624065;
        } else {
            i = 2131623990;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i7 = 2131748094;
        e eVar = this.q1;
        if (isEmpty) {
            u41 b0 = u41.b0(eVar);
            if (z2) {
                i7 = 2131745945;
            }
            du2.v(null, i7, b0, i, 36);
        } else {
            u41 b02 = u41.b0(eVar);
            if (z2) {
                i7 = 2131745945;
            }
            b02.I(i, ki6.M0(i7, null), str).j();
        }
        if (j != 0 && this.j2) {
            gj7 w1 = gj7.w1(this.a);
            long j3 = this.T1.id;
            b = 0;
            lr0 lr0Var = new lr0((byte) 0);
            ?? tLMethod = new TLMethod();
            tLMethod.community = w1.j1(j3);
            tLMethod.participant = w1.n1(j);
            tLMethod.unban = false;
            w1.getConnectionsManager().sendRequestTyped(tLMethod, new lc((byte) 0), new j00(w1, j3, lr0Var));
        } else {
            b = 0;
        }
        ArrayList arrayList2 = this.V1;
        ArrayList arrayList3 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
            public final xh3 b;

            {
                this.b = this;
            }

            public final Predicate and(Predicate predicate) {
                byte b2 = b;
                return Predicate$CC.$default$and(this, predicate);
            }

            public final Predicate negate() {
                byte b2 = b;
                return Predicate$CC.$default$negate(this);
            }

            public final Predicate or(Predicate predicate) {
                byte b2 = b;
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override
            public final boolean test(Object obj) {
                byte b2 = b;
                xh3 xh3Var = this.b;
                xa7 xa7Var = (xa7) obj;
                switch (b2) {
                    case 0:
                        long j4 = xh3Var.W1;
                        cic cicVar = xa7Var.k.peer_id;
                        if ((cicVar == null || cicVar.chat_id == (-j4)) && j4 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        cic cicVar2 = xa7Var.k.peer_id;
                        if (cicVar2 == null) {
                            return false;
                        }
                        long j5 = cicVar2.chat_id;
                        long j6 = xh3Var.W1;
                        if (j5 != (-j6) || j6 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        cic cicVar3 = xa7Var.k.peer_id;
                        if (cicVar3 == null || cicVar3.chat_id == (-xh3Var.W1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new v10((byte) 6)).collect(Collectors.toCollection(new kn1(b)));
        ArrayList arrayList4 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
            public final xh3 b;

            {
                this.b = this;
            }

            public final Predicate and(Predicate predicate) {
                byte b2 = b;
                return Predicate$CC.$default$and(this, predicate);
            }

            public final Predicate negate() {
                byte b2 = b;
                return Predicate$CC.$default$negate(this);
            }

            public final Predicate or(Predicate predicate) {
                byte b2 = b;
                return Predicate$CC.$default$or(this, predicate);
            }

            @Override
            public final boolean test(Object obj) {
                byte b2 = b;
                xh3 xh3Var = this.b;
                xa7 xa7Var = (xa7) obj;
                switch (b2) {
                    case 0:
                        long j4 = xh3Var.W1;
                        cic cicVar = xa7Var.k.peer_id;
                        if ((cicVar == null || cicVar.chat_id == (-j4)) && j4 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        cic cicVar2 = xa7Var.k.peer_id;
                        if (cicVar2 == null) {
                            return false;
                        }
                        long j5 = cicVar2.chat_id;
                        long j6 = xh3Var.W1;
                        if (j5 != (-j6) || j6 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        cic cicVar3 = xa7Var.k.peer_id;
                        if (cicVar3 == null || cicVar3.chat_id == (-xh3Var.W1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new v10((byte) 6)).collect(Collectors.toCollection(new kn1((byte) 0)));
        tub tubVar = this.S1;
        wh3 wh3Var4 = this.d2;
        if (z7) {
            if (!this.x2) {
                wh3Var4.b(new ew2(this, arrayList3, arrayList4, (byte) 6));
            }
            wh3Var = wh3Var4;
        } else {
            if (!arrayList3.isEmpty()) {
                wh3Var = wh3Var4;
                gj7.w1(this.a).X(arrayList3, null, null, -tubVar.id, this.X1, false, this.Y1);
            } else {
                wh3Var = wh3Var4;
            }
            if (!arrayList4.isEmpty()) {
                gj7.w1(this.a).X(arrayList4, null, null, this.W1, this.X1, true, this.Y1);
            }
        }
        wh3Var3.c(new rh3(this, (byte) 3));
        for (int i8 = 0; i8 < wh3Var2.g; i8++) {
            if (wh3Var2.d[i8] && ((zArr = wh3Var2.e) == null || zArr[i8])) {
                TLObject tLObject = (TLObject) wh3Var2.c.get(i8);
                if (z7) {
                    int size2 = arrayList3.size();
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj = arrayList3.get(i9);
                        i9++;
                        int intValue = ((Integer) obj).intValue();
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.peer = gj7.o1(tubVar);
                        tLMethod2.id = intValue;
                        tLMethod2.reaction_peer = gj7.r1(tLObject);
                        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod2, null);
                    }
                } else {
                    ArrayList<Integer> arrayList5 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
                        public final xh3 b;

                        {
                            this.b = this;
                        }

                        public final Predicate and(Predicate predicate) {
                            byte b2 = b;
                            return Predicate$CC.$default$and(this, predicate);
                        }

                        public final Predicate negate() {
                            byte b2 = b;
                            return Predicate$CC.$default$negate(this);
                        }

                        public final Predicate or(Predicate predicate) {
                            byte b2 = b;
                            return Predicate$CC.$default$or(this, predicate);
                        }

                        @Override
                        public final boolean test(Object obj2) {
                            byte b2 = b;
                            xh3 xh3Var = this.b;
                            xa7 xa7Var = (xa7) obj2;
                            switch (b2) {
                                case 0:
                                    long j4 = xh3Var.W1;
                                    cic cicVar = xa7Var.k.peer_id;
                                    if ((cicVar == null || cicVar.chat_id == (-j4)) && j4 != 0) {
                                        return false;
                                    }
                                    return true;
                                case 1:
                                    cic cicVar2 = xa7Var.k.peer_id;
                                    if (cicVar2 == null) {
                                        return false;
                                    }
                                    long j5 = cicVar2.chat_id;
                                    long j6 = xh3Var.W1;
                                    if (j5 != (-j6) || j6 == 0) {
                                        return false;
                                    }
                                    return true;
                                default:
                                    cic cicVar3 = xa7Var.k.peer_id;
                                    if (cicVar3 == null || cicVar3.chat_id == (-xh3Var.W1)) {
                                        return false;
                                    }
                                    return true;
                            }
                        }
                    }).filter(new jn1(tLObject, (byte) 1)).map(new v10((byte) 6)).collect(Collectors.toCollection(new kn1((byte) 0)));
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.id = new ArrayList<>();
                    tLMethod3.channel = gj7.k1(tubVar);
                    if (tLObject instanceof qzc) {
                        tLMethod3.participant = gj7.q1((qzc) tLObject);
                    } else if (tLObject instanceof tub) {
                        tLMethod3.participant = gj7.o1((tub) tLObject);
                    }
                    tLMethod3.id = arrayList5;
                    ConnectionsManager.getInstance(this.a).sendRequest(tLMethod3, null);
                }
            }
        }
        if (this.t2) {
            wh3Var.b(new rh3(this, (byte) 0));
            return;
        }
        wh3Var.c(new rh3(this, (byte) 1));
        this.e2.c(new rh3(this, (byte) 2));
    }

    @Override
    public final void dismiss() {
        boolean z;
        SharedPreferences.Editor edit = gj7.w1(this.a).d4.edit();
        edit.putBoolean("delete_report", this.c2.a());
        edit.putBoolean("delete_deleteAll", this.d2.a());
        if (!this.a2 && this.f2.a()) {
            z = true;
        } else {
            z = false;
        }
        edit.putBoolean("delete_ban", z);
        edit.apply();
        super.dismiss();
    }

    @Override
    public final void m0() {
        super.m0();
        int u0 = aje.u0(aje.U6, this.K0);
        if (u0 != this.A2) {
            this.A2 = u0;
            p0(u0);
        }
    }

    @Override
    public final void show() {
        super.show();
        n41.e();
    }
}
