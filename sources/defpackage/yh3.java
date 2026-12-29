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
public final class yh3 extends d01 {
    public int A2;
    public f8f R1;
    public final bxb S1;
    public final bxb T1;
    public final boolean U1;
    public final ArrayList V1;
    public final long W1;
    public final int X1;
    public final int Y1;
    public final Runnable Z1;
    public boolean a2;
    public final boolean b2;
    public final xh3 c2;
    public final xh3 d2;
    public final xh3 e2;
    public final xh3 f2;
    public final boolean[] g2;
    public final boolean[] h2;
    public final boolean i2;
    public boolean j2;
    public final long k2;
    public t9d l2;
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

    public yh3(org.telegram.ui.ActionBar.e r20, defpackage.bxb r21, java.util.ArrayList r22, java.util.ArrayList r23, org.telegram.tgnet.TLRPC.ChannelParticipant[] r24, long r25, int r27, int r28, boolean r29, java.lang.Runnable r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yh3.<init>(org.telegram.ui.ActionBar.e, bxb, java.util.ArrayList, java.util.ArrayList, org.telegram.tgnet.TLRPC$ChannelParticipant[], long, int, int, boolean, java.lang.Runnable):void");
    }

    @Override
    public final boolean A0(View view, float f, float f2) {
        return !(view instanceof gn2);
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, this.q1.getClassGuid(), true, new qh3(this, (byte) 0), this.K0);
        this.R1 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        boolean[] zArr;
        if (this.u2) {
            if (this.w2) {
                return fj6.M0(2131751446, null);
            }
            if (this.x2) {
                return fj6.M0(2131751428, null);
            }
            return fj6.G(1, "DeleteReactionOptionsTitle", new Object[0]);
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
                    xh3 xh3Var = this.d2;
                    if (i3 >= xh3Var.g) {
                        break;
                    }
                    if (xh3Var.d[i3] && ((zArr = xh3Var.e) == null || zArr[i3])) {
                        TLObject tLObject = (TLObject) xh3Var.c.get(i3);
                        iArr[0] = iArr[0] + this.m2[i3];
                    }
                    i3++;
                }
            }
        }
        return fj6.G(iArr[0], "DeleteOptionsTitle", new Object[0]);
    }

    public final boolean U0() {
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.p2;
        if (tL_chatBannedRights.send_photos && tL_chatBannedRights.send_videos && tL_chatBannedRights.send_stickers && tL_chatBannedRights.send_audios && tL_chatBannedRights.send_docs && tL_chatBannedRights.send_voices && tL_chatBannedRights.send_roundvideos && tL_chatBannedRights.embed_links && tL_chatBannedRights.send_polls && tL_chatBannedRights.send_reactions) {
            return true;
        }
        return false;
    }

    public final void V0(ArrayList arrayList, xh3 xh3Var) {
        boolean z;
        boolean e = xh3Var.e();
        int i = xh3Var.g;
        byte b = xh3Var.a;
        if (e) {
            boolean d = xh3Var.d();
            String str = xh3Var.b;
            boolean z2 = false;
            if (!d) {
                v6f A = v6f.A(b, str);
                if (xh3Var.i > 0) {
                    z2 = true;
                }
                A.N(z2);
                arrayList.add(A);
                return;
            }
            int i2 = xh3Var.i;
            if (i2 <= 0) {
                if (xh3Var.e != null) {
                    i2 = xh3Var.h;
                } else {
                    i2 = i;
                }
            }
            String valueOf = String.valueOf(i2);
            v6f v6fVar = new v6f(36);
            v6fVar.d = b;
            v6fVar.m = str;
            v6fVar.p = valueOf;
            if (xh3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            v6fVar.N(z);
            v6fVar.f = xh3Var.f;
            v6fVar.E = new hd1(this, xh3Var, (byte) 29);
            arrayList.add(v6fVar);
            if (!xh3Var.f) {
                for (int i3 = 0; i3 < i; i3++) {
                    boolean[] zArr = xh3Var.e;
                    if (zArr == null || zArr[i3]) {
                        v6f v6fVar2 = new v6f(37);
                        v6fVar2.d = (b << 24) | i3;
                        v6fVar2.H = (TLObject) xh3Var.c.get(i3);
                        v6fVar2.N(xh3Var.d[i3]);
                        v6fVar2.i = 1;
                        arrayList.add(v6fVar2);
                    }
                }
            }
        }
    }

    public final void W0(TLObject tLObject, g8c g8cVar, int i, int[] iArr) {
        if (tLObject instanceof jfd) {
            this.m2[i] = ((jfd) tLObject).count - ((int) Collection.EL.stream(this.V1).filter(new kn1(g8cVar, (byte) 2)).count());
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
            xh3 xh3Var = this.d2;
            int i = xh3Var.g;
            this.m2 = new int[i];
            int[] iArr = {i};
            for (int i2 = 0; i2 < xh3Var.g; i2++) {
                k5e k5eVar = new k5e();
                k5eVar.peer = mk7.o1(this.S1);
                k5eVar.q = "";
                g8c r1 = mk7.r1((TLObject) xh3Var.c.get(i2));
                k5eVar.from_id = r1;
                k5eVar.flags |= 1;
                k5eVar.filter = new tic((byte) 2);
                k5eVar.limit = 1;
                ConnectionsManager.getInstance(this.a).sendRequest(k5eVar, new vi(this, r1, i2, iArr, (byte) 3));
            }
        }
    }

    public final void Y0() {
        boolean z;
        boolean z2;
        boolean z3 = this.a2;
        boolean z4 = false;
        xh3 xh3Var = this.f2;
        if (z3 && xh3Var.e()) {
            if (xh3Var.i > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.y2 = z2;
        }
        if (this.a2 && xh3Var.e() && xh3Var.i == 0) {
            xh3Var.f();
        } else if (!this.a2 && xh3Var.e()) {
            boolean z5 = this.y2;
            if (xh3Var.i > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z5 != z) {
                xh3Var.f();
            }
        }
        if (!this.a2 && xh3Var.e()) {
            if (xh3Var.i > 0) {
                z4 = true;
            }
            this.y2 = z4;
        }
    }

    @Override
    public final void Z() {
        Rect rect = nm.Q;
        ch9 ch9Var = this.m1;
        rect.set(0, 0, ch9Var.getMeasuredWidth(), ch9Var.getMeasuredHeight() - nm.M(34.0f));
        ch9Var.setClipBounds(rect);
    }

    public final void Z0(boolean z) {
        String str;
        boolean z2;
        int i;
        final byte b;
        xh3 xh3Var;
        boolean[] zArr;
        t9d t9dVar;
        int i2;
        boolean z3;
        CharSequence charSequence;
        long j = this.k2;
        boolean z4 = true;
        boolean z5 = false;
        if (z && this.j2 && (t9dVar = this.l2) != null && !t9dVar.creator_chat_ids.isEmpty()) {
            Context context = getContext();
            ule uleVar = this.K0;
            int i3 = this.a;
            ArrayList<Long> arrayList = this.l2.creator_chat_ids;
            sh3 sh3Var = new sh3(this, (byte) 6);
            rh3 rh3Var = new rh3(this, (byte) 0);
            Pattern pattern = qk.a;
            LinearLayout j2 = y69.j(context, 1);
            ze[] zeVarArr = new ze[1];
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uleVar, context);
            String M0 = fj6.M0(2131751878, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = nm.X2(fj6.G(arrayList.size(), "CommunityBanWarningMessage", gj3.r(i3, j)));
            alertDialog$Builder.j(fj6.M0(2131753683, null), new l0(rh3Var, (byte) 15));
            alertDialog$Builder.g(fj6.M0(2131752532, null), null);
            alertDialog$Builder.n(j2);
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Long l = arrayList.get(i4);
                i4++;
                Long l2 = l;
                ze zeVar2 = zeVar;
                long longValue = l2.longValue();
                bxb O0 = mk7.w1(i3).O0(l2);
                dxb P0 = mk7.w1(i3).P0(longValue);
                if (O0 == null) {
                    zeVar = zeVar2;
                } else {
                    v91 v91Var = new v91(uleVar, context, z4);
                    ((TextView) v91Var.c).setText(gj3.l(O0));
                    TextView textView = (TextView) v91Var.d;
                    if (P0 != null) {
                        i2 = size;
                        z3 = false;
                        charSequence = fj6.G(P0.participants_count, "Members", new Object[0]);
                    } else {
                        i2 = size;
                        z3 = false;
                        charSequence = null;
                    }
                    textView.setText(charSequence);
                    ((cg0) v91Var.b).g(O0, new sd0(O0));
                    v91Var.setBackground(yle.L0(z3));
                    v91Var.setOnClickListener(new uh(zeVarArr, sh3Var, longValue, (byte) 0));
                    j2.addView(v91Var, euh.o(-1, -2));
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
                ane.X(textView2, yle.k7, null);
                return;
            }
            return;
        }
        dismiss();
        Runnable runnable = this.Z1;
        if (runnable != null) {
            runnable.run();
        }
        xh3 xh3Var2 = this.c2;
        int i5 = xh3Var2.i;
        if (i5 > 0) {
            str = fj6.G(i5, "UsersReported", new Object[0]);
        } else {
            str = "";
        }
        xh3 xh3Var3 = this.f2;
        if (xh3Var3.i > 0) {
            if (!TextUtils.isEmpty(str)) {
                str = str.concat("\n");
            }
            boolean z6 = this.a2;
            int i6 = xh3Var3.i;
            if (z6) {
                str = str.concat(fj6.G(i6, "UsersRestricted", new Object[0]));
            } else {
                str = str.concat(fj6.G(i6, "UsersBanned", new Object[0]));
            }
        }
        boolean z7 = this.u2;
        if (z7 && !this.w2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (xh3Var3.i > 0) {
            i = 2131624065;
        } else {
            i = 2131623990;
        }
        boolean isEmpty = TextUtils.isEmpty(str);
        int i7 = 2131748061;
        e eVar = this.q1;
        if (isEmpty) {
            v41 b0 = v41.b0(eVar);
            if (z2) {
                i7 = 2131745912;
            }
            eu2.v(null, i7, b0, i, 36);
        } else {
            v41 b02 = v41.b0(eVar);
            if (z2) {
                i7 = 2131745912;
            }
            b02.I(i, fj6.M0(i7, null), str).j();
        }
        if (j != 0 && this.j2) {
            mk7 w1 = mk7.w1(this.a);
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
            public final yh3 b;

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
                yh3 yh3Var = this.b;
                dc7 dc7Var = (dc7) obj;
                switch (b2) {
                    case 0:
                        long j4 = yh3Var.W1;
                        ukc ukcVar = dc7Var.k.peer_id;
                        if ((ukcVar == null || ukcVar.chat_id == (-j4)) && j4 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        ukc ukcVar2 = dc7Var.k.peer_id;
                        if (ukcVar2 == null) {
                            return false;
                        }
                        long j5 = ukcVar2.chat_id;
                        long j6 = yh3Var.W1;
                        if (j5 != (-j6) || j6 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        ukc ukcVar3 = dc7Var.k.peer_id;
                        if (ukcVar3 == null || ukcVar3.chat_id == (-yh3Var.W1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new v10((byte) 6)).collect(Collectors.toCollection(new ln1(b)));
        ArrayList arrayList4 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
            public final yh3 b;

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
                yh3 yh3Var = this.b;
                dc7 dc7Var = (dc7) obj;
                switch (b2) {
                    case 0:
                        long j4 = yh3Var.W1;
                        ukc ukcVar = dc7Var.k.peer_id;
                        if ((ukcVar == null || ukcVar.chat_id == (-j4)) && j4 != 0) {
                            return false;
                        }
                        return true;
                    case 1:
                        ukc ukcVar2 = dc7Var.k.peer_id;
                        if (ukcVar2 == null) {
                            return false;
                        }
                        long j5 = ukcVar2.chat_id;
                        long j6 = yh3Var.W1;
                        if (j5 != (-j6) || j6 == 0) {
                            return false;
                        }
                        return true;
                    default:
                        ukc ukcVar3 = dc7Var.k.peer_id;
                        if (ukcVar3 == null || ukcVar3.chat_id == (-yh3Var.W1)) {
                            return false;
                        }
                        return true;
                }
            }
        }).map(new v10((byte) 6)).collect(Collectors.toCollection(new ln1((byte) 0)));
        bxb bxbVar = this.S1;
        xh3 xh3Var4 = this.d2;
        if (z7) {
            if (!this.x2) {
                xh3Var4.b(new fw2(this, arrayList3, arrayList4, (byte) 6));
            }
            xh3Var = xh3Var4;
        } else {
            if (!arrayList3.isEmpty()) {
                xh3Var = xh3Var4;
                mk7.w1(this.a).X(arrayList3, null, null, -bxbVar.id, this.X1, false, this.Y1);
            } else {
                xh3Var = xh3Var4;
            }
            if (!arrayList4.isEmpty()) {
                mk7.w1(this.a).X(arrayList4, null, null, this.W1, this.X1, true, this.Y1);
            }
        }
        xh3Var3.c(new sh3(this, (byte) 3));
        for (int i8 = 0; i8 < xh3Var2.g; i8++) {
            if (xh3Var2.d[i8] && ((zArr = xh3Var2.e) == null || zArr[i8])) {
                TLObject tLObject = (TLObject) xh3Var2.c.get(i8);
                if (z7) {
                    int size2 = arrayList3.size();
                    int i9 = 0;
                    while (i9 < size2) {
                        Object obj = arrayList3.get(i9);
                        i9++;
                        int intValue = ((Integer) obj).intValue();
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.peer = mk7.o1(bxbVar);
                        tLMethod2.id = intValue;
                        tLMethod2.reaction_peer = mk7.r1(tLObject);
                        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod2, null);
                    }
                } else {
                    ArrayList<Integer> arrayList5 = (ArrayList) Collection.EL.stream(arrayList2).filter(new Predicate(this) {
                        public final yh3 b;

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
                            yh3 yh3Var = this.b;
                            dc7 dc7Var = (dc7) obj2;
                            switch (b2) {
                                case 0:
                                    long j4 = yh3Var.W1;
                                    ukc ukcVar = dc7Var.k.peer_id;
                                    if ((ukcVar == null || ukcVar.chat_id == (-j4)) && j4 != 0) {
                                        return false;
                                    }
                                    return true;
                                case 1:
                                    ukc ukcVar2 = dc7Var.k.peer_id;
                                    if (ukcVar2 == null) {
                                        return false;
                                    }
                                    long j5 = ukcVar2.chat_id;
                                    long j6 = yh3Var.W1;
                                    if (j5 != (-j6) || j6 == 0) {
                                        return false;
                                    }
                                    return true;
                                default:
                                    ukc ukcVar3 = dc7Var.k.peer_id;
                                    if (ukcVar3 == null || ukcVar3.chat_id == (-yh3Var.W1)) {
                                        return false;
                                    }
                                    return true;
                            }
                        }
                    }).filter(new kn1(tLObject, (byte) 1)).map(new v10((byte) 6)).collect(Collectors.toCollection(new ln1((byte) 0)));
                    ?? tLMethod3 = new TLMethod();
                    tLMethod3.id = new ArrayList<>();
                    tLMethod3.channel = mk7.k1(bxbVar);
                    if (tLObject instanceof k2d) {
                        tLMethod3.participant = mk7.q1((k2d) tLObject);
                    } else if (tLObject instanceof bxb) {
                        tLMethod3.participant = mk7.o1((bxb) tLObject);
                    }
                    tLMethod3.id = arrayList5;
                    ConnectionsManager.getInstance(this.a).sendRequest(tLMethod3, null);
                }
            }
        }
        if (this.t2) {
            xh3Var.b(new sh3(this, (byte) 0));
            return;
        }
        xh3Var.c(new sh3(this, (byte) 1));
        this.e2.c(new sh3(this, (byte) 2));
    }

    @Override
    public final void dismiss() {
        boolean z;
        SharedPreferences.Editor edit = mk7.w1(this.a).d4.edit();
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
        int u0 = yle.u0(yle.U6, this.K0);
        if (u0 != this.A2) {
            this.A2 = u0;
            p0(u0);
        }
    }

    @Override
    public final void show() {
        super.show();
        o41.e();
    }
}
