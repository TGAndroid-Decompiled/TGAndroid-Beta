package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;
public final class y92 extends r32 implements c6c, k4b, r18 {
    public static final i83 H1 = fe2.V;
    public boolean A0;
    public ee A1;
    public int B0;
    public int B1;
    public int C0;
    public final ww8 C1;
    public int D0;
    public Drawable D1;
    public int E0;
    public Drawable E1;
    public int F0;
    public int F1;
    public int G0;
    public int G1;
    public int H0;
    public int I0;
    public int J0;
    public int K0;
    public int L0;
    public final boolean M;
    public int M0;
    public final w92 N;
    public int N0;
    public final a7c O;
    public int O0;
    public final n92 P;
    public int P0;
    public final f52 Q;
    public int Q0;
    public final p92 R;
    public int R0;
    public final qr5 S;
    public int S0;
    public i84 T;
    public int T0;
    public boolean U;
    public int U0;
    public boolean V;
    public int V0;
    public boolean W;
    public int W0;
    public int X0;
    public int Y0;
    public int Z0;
    public final boolean a0;
    public int a1;
    public final int b0;
    public final lwc b1;
    public final CharSequence[] c0;
    public final lwc c1;
    public final boolean[] d0;
    public final lwc[] d1;
    public int e0;
    public final ArrayList e1;
    public Editable f0;
    public int f1;
    public Editable g0;
    public int g1;
    public Editable h0;
    public final int h1;
    public final ljd i0;
    public final int[] i1;
    public boolean j0;
    public final o1 j1;
    public boolean k0;
    public boolean k1;
    public boolean l0;
    public int l1;
    public int m0;
    public boolean m1;
    public int n0;
    public int n1;
    public boolean o0;
    public boolean o1;
    public boolean p0;
    public boolean p1;
    public boolean q0;
    public int q1;
    public boolean r0;
    public int r1;
    public boolean s0;
    public int s1;
    public final boolean t0;
    public boolean t1;
    public boolean u0;
    public boolean u1;
    public boolean v0;
    public nx8 v1;
    public boolean w0;
    public boolean w1;
    public boolean x0;
    public boolean x1;
    public x92 y0;
    public final Paint y1;
    public int z0;
    public f61 z1;

    public y92(d42 d42Var, Context context, boolean z, f6c f6cVar, Boolean bool) {
        super(d42Var, f6cVar, context);
        this.e0 = 1;
        this.j0 = true;
        this.k0 = true;
        this.l0 = true;
        this.q0 = true;
        this.u0 = true;
        this.v0 = true;
        this.z0 = -1;
        lwc lwcVar = new lwc(this);
        this.b1 = lwcVar;
        lwc lwcVar2 = new lwc(this);
        this.c1 = lwcVar2;
        this.d1 = new lwc[]{lwcVar, lwcVar2};
        ArrayList arrayList = new ArrayList();
        this.e1 = arrayList;
        this.i1 = new int[]{3600, 10800, 28800, 86400, 259200};
        this.j1 = new o1(this, (byte) 19);
        this.k1 = false;
        this.l1 = -1;
        this.w1 = false;
        this.x1 = false;
        Paint paint = new Paint(1);
        this.y1 = paint;
        this.C1 = new ww8();
        this.M = z;
        int answersMaxCount = getAnswersMaxCount();
        this.b0 = answersMaxCount;
        this.c0 = new CharSequence[answersMaxCount];
        this.d0 = new boolean[answersMaxCount];
        boolean p = ztc.h(k5.a(this.d.Q2).a).p();
        this.a0 = p;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            this.r0 = booleanValue;
            this.t0 = booleanValue;
            boolean z2 = !booleanValue;
            this.l0 = z2;
            this.j0 = z2;
        }
        C0();
        paint.setColor(j6c.u0(j6c.Ql, this.c));
        this.d.B2.r.add(this);
        w92 w92Var = new w92(this, context, (byte) 0);
        this.N = w92Var;
        a7c a7cVar = new a7c(context, null, (byte) 3);
        this.O = a7cVar;
        setBlur3Capture(a7cVar);
        this.r = true;
        this.n = true;
        n92 n92Var = new n92(this);
        this.P = n92Var;
        a7cVar.setItemAnimator(n92Var);
        arrayList.clear();
        n92Var.m = false;
        n92Var.C = false;
        n92Var.o(i83.h);
        n92Var.n(350L);
        a7cVar.setClipToPadding(false);
        a7cVar.setVerticalScrollBarEnabled(false);
        a7cVar.setSections(true);
        f52 f52Var = new f52(this, cm.M(65.0f) + this.d.W.c, a7cVar, (byte) 3);
        this.Q = f52Var;
        a7cVar.setLayoutManager(f52Var);
        f52Var.O = true;
        new e66(new j30(this, (byte) 3)).h(a7cVar);
        addView(a7cVar, zdf.e(-1, -1, 51));
        a7cVar.setPreserveFocusAfterLayout(true);
        a7cVar.setAdapter(w92Var);
        a7cVar.setOnItemClickListener(new e92(this, f6cVar, d42Var, context));
        a7cVar.setOnScrollListener(new x(this, (byte) 22));
        qr5 qr5Var = new qr5(context, 4);
        this.S = qr5Var;
        qr5Var.setAlpha(0.0f);
        qr5Var.setVisibility(4);
        addView(qr5Var, zdf.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        this.h1 = ep7.s1(this.d.Q2).q4.X.f();
        this.i0 = new ljd(this.d.Q2);
        v18.f(this.d.Q2).b(this, v18.y0);
        if (p) {
            v18.e().b(this, v18.n4);
            ?? gxbVar = new gxb(context, this.d.Q2, null, f6cVar);
            this.R = gxbVar;
            gxbVar.H = true;
            gxbVar.I = true;
            gxbVar.setHorizontalPadding(cm.M(24.0f));
            addView((View) gxbVar, zdf.e(-2, 160, 51));
        }
        h0();
    }

    private int getAnswersMaxCount() {
        if (this.M) {
            return getMessagesController().q4.H3.f();
        }
        return getMessagesController().q4.U.f();
    }

    private int getCurrentAccount() {
        d42 d42Var = this.d;
        if (d42Var != null) {
            return d42Var.Q2;
        }
        return ztc.w0;
    }

    private ep7 getMessagesController() {
        return ep7.s1(getCurrentAccount());
    }

    public static CharSequence m0(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return charSequence;
        }
        CharSequence p1 = cm.p1(charSequence);
        while (TextUtils.indexOf(p1, "\n\n\n") >= 0) {
            p1 = TextUtils.replace(p1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        while (TextUtils.indexOf(p1, "\n\n\n") == 0) {
            p1 = TextUtils.replace(p1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        return p1;
    }

    public static f61 u0(e eVar, int i, yvc yvcVar, fq1 fq1Var) {
        if (eVar == null) {
            return null;
        }
        f61 f61Var = new f61(eVar.getContext(), eVar, eVar.getResourceProvider(), fq1Var);
        f61Var.g3 = new k92(f61Var, yvcVar, eVar);
        f61Var.h3 = new l92(yvcVar, f61Var);
        f61Var.s1.getClass();
        ChatAttachAlertPhotoLayout.D0();
        f61Var.X0(1, true);
        f61Var.Z(i);
        f61Var.y4 = new c92(yvcVar, (byte) 0);
        f61Var.b1 = new m92(f61Var, yvcVar, eVar);
        f61Var.c1 = new g21(yvcVar, f61Var, (byte) 29);
        f61Var.u0();
        f61Var.u(true, false);
        f61Var.show();
        return f61Var;
    }

    public final void A0(int i, zvc zvcVar, int i2, int i3) {
        y56 I = y56.I(this, null, new View(getContext()));
        I.s = (short) 0;
        I.t = false;
        I.b(2131232345, on6.M0(2131745875, null), new b92(this, i, (byte) 1), false);
        I.b(2131232122, on6.M0(2131751557, null), new b92(this, i, (byte) 2), true);
        cba cbaVar = new cba(getContext(), this.c);
        I.p = new go1(cbaVar, (byte) 1);
        I.j0 = cm.M(185.0f);
        I.b0();
        cbaVar.e(I);
        hn0 c = cbaVar.n.c(null, null, false);
        c.q(pfe.k(cbaVar.b));
        c.r(cm.M(8.0f));
        c.W.e = true;
        c.s(cm.M(16.0f));
        cbaVar.J = c;
        cbaVar.I = (Drawable) zvcVar.a(cbaVar.s);
        Point point = cm.q;
        int i4 = (point.x - i2) / 2;
        int i5 = (point.y - i3) / 2;
        int i6 = i2 + i4;
        int i7 = i3 + i5;
        c.setBounds(i4 - cm.M(8.0f), i5 - cm.M(8.0f), cm.M(8.0f) + i6, cm.M(8.0f) + i7);
        cbaVar.I.setBounds(i4, i5, i6, i7);
        ((FrameLayout.LayoutParams) cbaVar.y.getLayoutParams()).gravity = 1;
        cbaVar.P = true;
        cbaVar.show();
    }

    @Override
    public final void B() {
        this.d.D(true);
    }

    public final void B0() {
        f6c f6cVar = this.c;
        try {
            int u0 = j6c.u0(j6c.H6, f6cVar);
            int u02 = j6c.u0(j6c.e7, f6cVar);
            if (u0 != this.F1 || u02 != this.G1) {
                this.F1 = u0;
                this.G1 = u02;
                Drawable drawable = this.D1;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = this.E1;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.MULTIPLY));
                }
                a7c a7cVar = this.O;
                if (a7cVar != null) {
                    for (int i = 0; i < a7cVar.getChildCount(); i++) {
                        View childAt = a7cVar.getChildAt(i);
                        if (childAt instanceof b3c) {
                            childAt.invalidate();
                        }
                    }
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void C0() {
        boolean z;
        int i;
        this.D0 = -1;
        this.E0 = -1;
        this.F0 = -1;
        this.U0 = -1;
        this.Q0 = -1;
        this.W0 = -1;
        this.X0 = -1;
        this.Y0 = -1;
        this.Z0 = -1;
        this.R0 = -1;
        this.T0 = -1;
        this.S0 = -1;
        this.V0 = -1;
        lwc lwcVar = this.b1;
        lwcVar.b = -1;
        lwc lwcVar2 = this.c1;
        lwcVar2.b = -1;
        this.a1 = -1;
        this.N0 = -1;
        this.O0 = -1;
        this.J0 = -1;
        this.I0 = -1;
        this.M0 = -1;
        this.C0 = -1;
        this.A0 = true;
        int i2 = 3;
        this.f1 = 3;
        this.B0 = 2;
        boolean z2 = this.M;
        if (!z2) {
            this.f1 = 4;
            this.C0 = 3;
            i2 = 4;
        }
        int i3 = i2 + 1;
        this.G0 = i2;
        int i4 = i2 + 2;
        this.f1 = i4;
        this.H0 = i3;
        int i5 = this.e0;
        if (i5 != 0) {
            this.I0 = i4;
            i4 += i5;
            this.f1 = i4;
        }
        if (i5 != this.c0.length) {
            int i6 = i4 + 1;
            this.f1 = i6;
            this.J0 = i4;
            i4 = i6;
        }
        this.K0 = i4;
        int i7 = i4 + 2;
        this.f1 = i7;
        this.L0 = i4 + 1;
        if (z2) {
            i = i4 + 3;
            this.f1 = i;
            this.O0 = i7;
            if (this.v0) {
                int i8 = i4 + 4;
                this.f1 = i8;
                this.N0 = i;
                i = i8;
            }
        } else {
            TLRPC.Chat chat = ((zw1) this.d.n1).e;
            if (dg2.T(chat) && !chat.megagroup) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                int i9 = this.f1;
                this.f1 = i9 + 1;
                this.Q0 = i9;
            } else {
                this.p0 = true;
            }
            int i10 = this.f1;
            int i11 = i10 + 1;
            this.f1 = i11;
            this.U0 = i10;
            if (!z) {
                int i12 = i10 + 2;
                this.f1 = i12;
                this.R0 = i11;
                i11 = i12;
            } else {
                this.l0 = false;
            }
            this.S0 = i11;
            this.T0 = i11 + 1;
            int i13 = i11 + 3;
            this.f1 = i13;
            this.V0 = i11 + 2;
            if (z) {
                lwcVar.b = i13;
                i13 = i11 + 5;
                this.f1 = i13;
                lwcVar2.b = i11 + 4;
                if (lwcVar2.a) {
                    int i14 = i11 + 6;
                    this.f1 = i14;
                    this.a1 = i13;
                    i13 = i14;
                }
            }
            int i15 = i13 + 1;
            this.f1 = i15;
            this.W0 = i13;
            if (this.m0 != 0 || this.n0 != 0) {
                this.X0 = i15;
                int i16 = i13 + 3;
                this.Y0 = i13 + 2;
                int i17 = i13 + 4;
                this.f1 = i17;
                this.Z0 = i16;
                i15 = i17;
            }
            i = i15 + 1;
            this.f1 = i;
            this.M0 = i15;
            if (this.r0) {
                this.D0 = i;
                int i18 = i15 + 3;
                this.E0 = i15 + 2;
                int i19 = i15 + 4;
                this.f1 = i19;
                this.F0 = i18;
                i = i19;
            }
        }
        this.f1 = i + 1;
        this.P0 = i;
    }

    @Override
    public final void D(float f) {
        this.d.D(true);
    }

    @Override
    public final void H(boolean z) {
        p92 p92Var;
        if (!z && (p92Var = this.R) != null && !this.p1) {
            p92Var.f();
        }
    }

    @Override
    public final void I(int i) {
        int i2;
        boolean z;
        if (i == 40) {
            boolean z2 = this.M;
            int i3 = 0;
            int i4 = 1;
            d42 d42Var = this.d;
            CharSequence[] charSequenceArr = this.c0;
            if (z2) {
                CharSequence[] charSequenceArr2 = {m0(this.f0)};
                int i5 = d42Var.Q2;
                ArrayList<TLRPC.MessageEntity> Y = l47.d0(i5).Y(charSequenceArr2, true, true);
                CharSequence charSequence = charSequenceArr2[0];
                if (Y != null) {
                    int size = Y.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        TLRPC.MessageEntity messageEntity = Y.get(i6);
                        if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                            messageEntity.length = charSequence.length() - messageEntity.offset;
                        }
                    }
                }
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = new TLRPC.TL_messageMediaToDo();
                TLRPC.TodoList todoList = new TLRPC.TodoList();
                tL_messageMediaToDo.todo = todoList;
                boolean z3 = this.v0;
                if (z3 && this.u0) {
                    z = true;
                } else {
                    z = false;
                }
                todoList.others_can_append = z;
                todoList.others_can_complete = z3;
                todoList.title = new TLRPC.TL_textWithEntities();
                tL_messageMediaToDo.todo.title.text = charSequence.toString();
                tL_messageMediaToDo.todo.title.entities = Y;
                for (int i7 = 0; i7 < charSequenceArr.length; i7++) {
                    if (!TextUtils.isEmpty(m0(charSequenceArr[i7]))) {
                        CharSequence[] charSequenceArr3 = {m0(charSequenceArr[i7])};
                        ArrayList<TLRPC.MessageEntity> Y2 = l47.d0(i5).Y(charSequenceArr3, true, true);
                        CharSequence charSequence2 = charSequenceArr3[0];
                        if (Y2 != null) {
                            int size2 = Y2.size();
                            for (int i8 = 0; i8 < size2; i8++) {
                                TLRPC.MessageEntity messageEntity2 = Y2.get(i8);
                                if (messageEntity2.offset + messageEntity2.length > charSequence2.length()) {
                                    messageEntity2.length = charSequence2.length() - messageEntity2.offset;
                                }
                            }
                        }
                        TLRPC.TodoItem todoItem = new TLRPC.TodoItem();
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        todoItem.title = tL_textWithEntities;
                        tL_textWithEntities.text = charSequence2.toString();
                        todoItem.title.entities = Y2;
                        todoItem.id = tL_messageMediaToDo.todo.list.size() + 1;
                        tL_messageMediaToDo.todo.list.add(todoItem);
                    }
                }
                ek.X(i5, d42Var.j0(), d42Var.e0() + 1, new sd(this, (zw1) d42Var.n1, tL_messageMediaToDo, (byte) 13));
                return;
            }
            boolean z4 = this.r0;
            a7c a7cVar = this.O;
            boolean[] zArr = this.d0;
            if (z4 && !this.m1) {
                int i9 = 0;
                while (i3 < zArr.length) {
                    if (!TextUtils.isEmpty(m0(charSequenceArr[i3])) && zArr[i3]) {
                        i9++;
                    }
                    i3++;
                }
                if (i9 <= 0) {
                    for (int i10 = this.I0; i10 < this.I0 + this.e0; i10++) {
                        co9 N = a7cVar.N(i10);
                        if (N != null) {
                            View view = N.a;
                            if (view instanceof nx8) {
                                nx8 nx8Var = (nx8) view;
                                if (nx8Var.getTop() > cm.M(40.0f)) {
                                    p92 p92Var = this.R;
                                    if (p92Var != null) {
                                        p92Var.f();
                                    }
                                    String M0 = on6.M0(2131746761, null);
                                    qr5 qr5Var = this.S;
                                    qr5Var.setText(M0);
                                    qr5Var.c(nx8Var.getCheckBox());
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            int i11 = 0;
            while (true) {
                int length = charSequenceArr.length;
                ww8 ww8Var = this.C1;
                if (i11 < length) {
                    if (TextUtils.isEmpty(m0(charSequenceArr[i11])) && ww8Var.b(i11) != null) {
                        this.k1 = true;
                        this.l1 = i11;
                        a7cVar.E0(this.I0 + i11);
                        return;
                    }
                    i11++;
                } else {
                    CharSequence[] charSequenceArr4 = {m0(this.f0)};
                    int i12 = d42Var.Q2;
                    ArrayList<TLRPC.MessageEntity> Y3 = l47.d0(i12).Y(charSequenceArr4, true, true);
                    CharSequence charSequence3 = charSequenceArr4[0];
                    if (Y3 != null) {
                        int size3 = Y3.size();
                        for (int i13 = 0; i13 < size3; i13++) {
                            TLRPC.MessageEntity messageEntity3 = Y3.get(i13);
                            if (messageEntity3.offset + messageEntity3.length > charSequence3.length()) {
                                messageEntity3.length = charSequence3.length() - messageEntity3.offset;
                            }
                        }
                    }
                    TLRPC.TL_messageMediaPoll tL_messageMediaPoll = new TLRPC.TL_messageMediaPoll();
                    TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                    tL_messageMediaPoll.poll = tL_poll;
                    tL_poll.multiple_choice = this.q0;
                    tL_poll.quiz = this.r0;
                    tL_poll.public_voters = !this.p0;
                    tL_poll.open_answers = this.l0;
                    tL_poll.revoting_disabled = !this.j0;
                    tL_poll.shuffle_answers = this.k0;
                    tL_poll.subscribers_only = this.b1.a;
                    if (this.c1.a) {
                        ArrayList arrayList = this.e1;
                        if (!arrayList.isEmpty()) {
                            TLRPC.Poll poll = tL_messageMediaPoll.poll;
                            poll.flags |= 4096;
                            poll.countries_iso2.addAll(arrayList);
                        }
                    }
                    TLRPC.Poll poll2 = tL_messageMediaPoll.poll;
                    poll2.creator = true;
                    int i14 = this.m0;
                    if (i14 != 0) {
                        poll2.hide_results_until_close = this.o0;
                        poll2.close_period = i14;
                        poll2.flags |= 16;
                    } else {
                        int i15 = this.n0;
                        if (i15 != 0) {
                            poll2.hide_results_until_close = this.o0;
                            poll2.close_date = i15;
                            poll2.flags |= 32;
                        }
                    }
                    poll2.question = new TLRPC.TL_textWithEntities();
                    tL_messageMediaPoll.poll.question.text = charSequence3.toString();
                    tL_messageMediaPoll.poll.question.entities = Y3;
                    ArrayList arrayList2 = new ArrayList(this.b0);
                    int i16 = 0;
                    while (i16 < charSequenceArr.length) {
                        if (TextUtils.isEmpty(m0(charSequenceArr[i16]))) {
                            ww8Var.h(tL_messageMediaPoll.poll.answers.size());
                            i2 = i3;
                        } else {
                            CharSequence[] charSequenceArr5 = new CharSequence[i4];
                            charSequenceArr5[i3] = m0(charSequenceArr[i16]);
                            ArrayList<TLRPC.MessageEntity> Y4 = l47.d0(i12).Y(charSequenceArr5, i4, i4);
                            CharSequence charSequence4 = charSequenceArr5[i3];
                            if (Y4 != null) {
                                int size4 = Y4.size();
                                int i17 = i3;
                                while (i17 < size4) {
                                    TLRPC.MessageEntity messageEntity4 = Y4.get(i17);
                                    int i18 = i3;
                                    if (messageEntity4.offset + messageEntity4.length > charSequence4.length()) {
                                        messageEntity4.length = charSequence4.length() - messageEntity4.offset;
                                    }
                                    i17++;
                                    i3 = i18;
                                }
                            }
                            i2 = i3;
                            TLRPC.TL_pollAnswer tL_pollAnswer = new TLRPC.TL_pollAnswer();
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                            tL_pollAnswer.text = tL_textWithEntities2;
                            tL_textWithEntities2.text = charSequence4.toString();
                            tL_pollAnswer.text.entities = Y4;
                            byte[] bArr = new byte[1];
                            tL_pollAnswer.option = bArr;
                            bArr[i2] = (byte) (tL_messageMediaPoll.poll.answers.size() + 48);
                            if ((this.q0 || this.r0) && zArr[i16]) {
                                arrayList2.add(Integer.valueOf(tL_messageMediaPoll.poll.answers.size()));
                            }
                            tL_messageMediaPoll.poll.answers.add(tL_pollAnswer);
                        }
                        i16++;
                        i3 = i2;
                        i4 = 1;
                    }
                    int i19 = i3;
                    tL_messageMediaPoll.results = new TLRPC.TL_pollResults();
                    CharSequence m0 = m0(this.h0);
                    if (m0 != null) {
                        tL_messageMediaPoll.results.solution = m0.toString();
                        CharSequence[] charSequenceArr6 = new CharSequence[1];
                        charSequenceArr6[i19] = m0;
                        ArrayList<TLRPC.MessageEntity> Y5 = l47.d0(i12).Y(charSequenceArr6, true, true);
                        if (Y5 != null && !Y5.isEmpty()) {
                            tL_messageMediaPoll.results.solution_entities = Y5;
                        }
                        if (!TextUtils.isEmpty(tL_messageMediaPoll.results.solution)) {
                            tL_messageMediaPoll.results.flags |= 16;
                        }
                    }
                    ek.X(i12, d42Var.j0(), d42Var.e0() + 1, new hw0(this, (zw1) d42Var.n1, tL_messageMediaPoll, arrayList2, (byte) 6));
                    return;
                }
            }
        }
    }

    @Override
    public final void K() {
        w92 w92Var = this.N;
        if (w92Var != null) {
            w92Var.f();
        }
        if (this.a0) {
            n0(false);
            p92 p92Var = this.R;
            if (p92Var != null) {
                p92Var.f();
            }
            nx8 nx8Var = this.v1;
            if (nx8Var != null) {
                nx8Var.setEmojiButtonVisibility(false);
                this.v1.getTextView().clearFocus();
                cm.w1(this.v1.getEditField());
            }
        }
    }

    @Override
    public final void M(int i, int i2) {
        int i3;
        int M;
        boolean z;
        boolean z2 = this.w1;
        d42 d42Var = this.d;
        if (z2) {
            M = cm.M(52.0f);
            d42Var.M = false;
        } else {
            if (d42Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            M = i3 - cm.M(13.0f);
            if (M < 0) {
                M = 0;
            }
            if (this.w0 && !d42Var.J && !this.p1) {
                z = true;
            } else {
                z = false;
            }
            d42Var.M = z;
        }
        int i4 = M + d42Var.W.c;
        this.x0 = true;
        int i5 = this.g1;
        a7c a7cVar = this.O;
        if (i5 != i4 || a7cVar.getPaddingBottom() != this.f) {
            this.g1 = i4;
            a7cVar.x1(0, 0, 0, this.f);
            a7cVar.setItemAnimator(null);
            this.N.g(0);
        }
        this.x0 = false;
    }

    @Override
    public final void Q(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        int M;
        f0();
        if (this.a0) {
            int M2 = cm.M(50.0f);
            d42 d42Var = this.d;
            if (i > M2 && this.t1 && !cm.E && !d42Var.m()) {
                if (z) {
                    this.s1 = i;
                    ep7.d1().edit().putInt("kbd_height_land3", this.s1).commit();
                } else {
                    this.r1 = i;
                    ep7.d1().edit().putInt("kbd_height", this.r1).commit();
                }
            }
            if (this.p1) {
                if (z) {
                    i2 = this.s1;
                } else {
                    i2 = this.r1;
                }
                if (this.w1) {
                    i2 += cm.M(120.0f);
                }
                int i3 = i2 + d42Var.W.e;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T.getLayoutParams();
                int i4 = layoutParams.width;
                int i5 = d42Var.j0;
                if (i4 != i5 || layoutParams.height != i3 || this.x1 != this.w1) {
                    layoutParams.width = i5;
                    layoutParams.height = i3;
                    this.T.setLayoutParams(layoutParams);
                    this.q1 = layoutParams.height;
                    f0();
                    d42Var.B2.requestLayout();
                    boolean z4 = this.x1;
                    if (z4 != this.w1) {
                        if (z4) {
                            M = -cm.M(120.0f);
                        } else {
                            M = cm.M(120.0f);
                        }
                        d0(M);
                    }
                    this.x1 = this.w1;
                }
            }
            if (this.n1 != i || this.o1 != z) {
                this.n1 = i;
                this.o1 = z;
                boolean z5 = this.t1;
                nx8 nx8Var = this.v1;
                if (nx8Var != null) {
                    if (nx8Var.getEditField().isFocused() && ((d42Var.J || this.U) && i > 0)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.t1 = z2;
                } else {
                    this.t1 = false;
                    z2 = false;
                }
                if (z2 && this.p1) {
                    x0(0);
                }
                if (this.q1 != 0 && !(z3 = this.t1) && z3 != z5 && !this.p1) {
                    this.q1 = 0;
                    f0();
                    d42Var.B2.requestLayout();
                }
                if (this.t1 && this.V) {
                    this.V = false;
                    cm.r(this.j1);
                }
            }
        }
    }

    @Override
    public final void T(r32 r32Var) {
        d42 d42Var = this.d;
        try {
            d42Var.k2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.M) {
            setHeaderTitle(on6.M0(2131743574, null));
        } else if (this.t0) {
            setHeaderTitle(on6.M0(2131747939, null));
        } else {
            setHeaderTitle(on6.M0(2131747940, null));
        }
        d42Var.D(true);
        this.Q.g1(0, 0);
    }

    @Override
    public final void V() {
        this.O.E0(1);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.Rl));
        hashSet.add(Integer.valueOf(j6c.X6));
        hashSet.add(Integer.valueOf(j6c.c6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.Ei));
        hashSet.add(Integer.valueOf(j6c.B6));
        hashSet.add(Integer.valueOf(j6c.u6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.v6));
        hashSet.add(Integer.valueOf(j6c.U6));
        hashSet.add(Integer.valueOf(j6c.V6));
    }

    public final void c0() {
        p92 p92Var = this.R;
        if (p92Var != null) {
            p92Var.setDelegate(null);
            p92Var.f();
        }
        this.O.setItemAnimator(this.P);
        int i = this.e0;
        this.d0[i] = false;
        int i2 = i + 1;
        this.e0 = i2;
        int length = this.c0.length;
        w92 w92Var = this.N;
        if (i2 == length) {
            w92Var.s(this.J0);
        }
        w92Var.i(this.J0);
        C0();
        this.z0 = (this.I0 + this.e0) - 1;
        w92Var.g(this.K0);
        w92Var.g(this.P0);
    }

    public final void d0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new to1(this, f, (byte) 3));
        ofFloat.addListener(new g92(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(H1);
        ofFloat.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.WebPage webPage;
        if (i == v18.y0) {
            cu6 cu6Var = (cu6) objArr[0];
            for (Map.Entry entry : this.i0.b.entrySet()) {
                if (entry.getValue() != null && (webPage = (TLRPC.WebPage) cu6Var.f(((TLRPC.WebPage) entry.getValue()).id)) != null) {
                    entry.setValue(webPage);
                }
            }
            ww8 ww8Var = this.C1;
            int size = ww8Var.a.size();
            for (int i3 = 0; i3 < size; i3++) {
                nw8 nw8Var = (nw8) ww8Var.a.get(i3);
                if (nw8Var instanceof sw8) {
                    j0((sw8) nw8Var, true);
                }
            }
        } else if (i == v18.n4) {
            i84 i84Var = this.T;
            if (i84Var != null) {
                i84Var.T.m1();
            }
            nx8 nx8Var = this.v1;
            if (nx8Var != null) {
                int currentTextColor = nx8Var.getEditField().getCurrentTextColor();
                this.v1.getEditField().setTextColor(-1);
                this.v1.getEditField().setTextColor(currentTextColor);
            }
        }
    }

    public final void e0() {
        boolean z;
        if (!this.r0 && !this.p0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.l0 = false;
        }
        int i = this.R0;
        if (i < 0) {
            return;
        }
        co9 N = this.O.N(i);
        if (N == null) {
            this.N.g(this.R0);
            return;
        }
        lx8 lx8Var = (lx8) N.a;
        if (!z) {
            lx8Var.setChecked(false);
        }
        lx8Var.getCheckBox().a.a(!z, true);
    }

    public final void f0() {
        if (this.U && this.d.J) {
            this.U = false;
        }
    }

    public final boolean g0() {
        boolean z;
        int i;
        int i2;
        if (TextUtils.isEmpty(m0(this.f0)) && TextUtils.isEmpty(m0(this.g0)) && TextUtils.isEmpty(m0(this.h0)) && this.C1.a.size() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            for (int i3 = 0; i3 < this.e0 && (z = TextUtils.isEmpty(m0(this.c0[i3]))); i3++) {
            }
        }
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.n1.getParentActivity());
            boolean z2 = this.M;
            if (z2) {
                i = 2131752542;
            } else {
                i = 2131752548;
            }
            String M0 = on6.M0(i, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            if (z2) {
                i2 = 2131752543;
            } else {
                i2 = 2131752549;
            }
            eeVar.X = on6.M0(i2, null);
            alertDialog$Builder.j(on6.M0(2131747186, null), new wd(this) {
                public final y92 b;

                {
                    this.b = this;
                }

                @Override
                public final void p(ee eeVar2, int i4) {
                    byte b = r2;
                    y92 y92Var = this.b;
                    switch (b) {
                        case 0:
                            y92Var.d.dismiss();
                            return;
                        default:
                            y92Var.d.D0();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(on6.M0(2131752564, null), new wd(this) {
                public final y92 b;

                {
                    this.b = this;
                }

                @Override
                public final void p(ee eeVar2, int i4) {
                    byte b = r2;
                    y92 y92Var = this.b;
                    switch (b) {
                        case 0:
                            y92Var.d.dismiss();
                            return;
                        default:
                            y92Var.d.D0();
                            return;
                    }
                }
            });
            eeVar.setOnCancelListener(new zt0(this, (byte) 5));
            eeVar.R = new n1(this, (byte) 16);
            this.A1 = alertDialog$Builder.o();
        }
        return z;
    }

    @Override
    public int getButtonsHideOffset() {
        return cm.M(70.0f);
    }

    @Override
    public int getCurrentItemTop() {
        View childAt;
        co9 W;
        int i;
        a7c a7cVar = this.O;
        if (a7cVar.getChildCount() <= 1 || (childAt = a7cVar.getChildAt(1)) == null) {
            return Integer.MAX_VALUE;
        }
        View I = a7cVar.I(childAt);
        if (I == null) {
            W = null;
        } else {
            W = a7cVar.W(I);
        }
        lm9 lm9Var = (lm9) W;
        int y = (((int) childAt.getY()) - this.d.W.c) - cm.M(20.0f);
        if (y > 0 && lm9Var != null && lm9Var.b() == 1) {
            i = y;
        } else {
            i = 0;
        }
        if (y < 0 || lm9Var == null || lm9Var.b() != 1) {
            y = i;
        }
        return cm.M(25.0f) + y;
    }

    public int getEmojiPadding() {
        return this.q1;
    }

    @Override
    public int getFirstOffset() {
        return cm.M(17.0f) + getListTopPadding();
    }

    @Override
    public y32 getHeaderSpec() {
        y32 headerSpec = super.getHeaderSpec();
        headerSpec.c = headerSpec.a;
        return headerSpec;
    }

    @Override
    public int getListTopPadding() {
        return this.g1;
    }

    @Override
    public int getOwnEmojiPadding() {
        return getEmojiPadding();
    }

    @Override
    public View getOwnEmojiPanelView() {
        return this.T;
    }

    @Override
    public int getOwnEmojiSearchPadding() {
        if (this.T != null && this.w1) {
            return cm.M(120.0f);
        }
        return 0;
    }

    @Override
    public int getSheetTopMoveDelta() {
        return -cm.M(3.0f);
    }

    @Override
    public ArrayList<o7c> getThemeDescriptions() {
        ArrayList<o7c> arrayList = new ArrayList<>();
        int i = j6c.u5;
        a7c a7cVar = this.O;
        arrayList.add(new o7c(a7cVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(a7cVar, 16, new Class[]{q92.class}, (Paint) null, (Drawable[]) null, (n7c) null, j6c.U6));
        int i2 = j6c.j7;
        arrayList.add(new o7c(a7cVar, 262144, new Class[]{qq5.class}, new String[]{"textView2"}, (Drawable[]) null, (n7c) null, i2));
        int i3 = j6c.g6;
        arrayList.add(new o7c(a7cVar, 8388608, new Class[]{nx8.class}, new String[]{"deleteImageView"}, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c(a7cVar, 8388608, new Class[]{nx8.class}, new String[]{"moveImageView"}, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c(a7cVar, 262144, new Class[]{nx8.class}, new String[]{"textView2"}, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(a7cVar, 0, new Class[]{nx8.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i3));
        int i4 = j6c.e7;
        arrayList.add(new o7c(a7cVar, 0, new Class[]{nx8.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i4));
        arrayList.add(new o7c(a7cVar, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, j6c.G6));
        int i5 = j6c.H6;
        arrayList.add(new o7c(a7cVar, 0, new Class[]{f3c.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i5));
        arrayList.add(new o7c(a7cVar, 32, new Class[]{b3c.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, i5));
        arrayList.add(new o7c(a7cVar, 0, new Class[]{b3c.class}, new String[]{"imageView"}, (Drawable[]) null, (n7c) null, i4));
        return arrayList;
    }

    public final void h0() {
        int i;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        boolean z3 = this.r0;
        CharSequence[] charSequenceArr = this.c0;
        boolean z4 = false;
        if (z3) {
            int i4 = 0;
            i = 0;
            while (true) {
                boolean[] zArr = this.d0;
                if (i4 >= zArr.length) {
                    break;
                }
                if (!TextUtils.isEmpty(m0(charSequenceArr[i4])) && zArr[i4]) {
                    i++;
                }
                i4++;
            }
        } else {
            i = 0;
        }
        if (this.M) {
            i2 = getMessagesController().q4.R2.f();
            i3 = getMessagesController().q4.S2.f();
        } else {
            i2 = 255;
            i3 = 100;
        }
        if ((TextUtils.isEmpty(m0(this.g0)) || this.g0.length() <= this.h1) && ((TextUtils.isEmpty(m0(this.h0)) || this.h0.length() <= 200) && !TextUtils.isEmpty(m0(this.f0)) && this.f0.length() <= i2)) {
            z = true;
        } else {
            z = false;
        }
        int i5 = 0;
        int i6 = 0;
        boolean z5 = false;
        while (true) {
            if (i5 >= charSequenceArr.length) {
                break;
            }
            if (!TextUtils.isEmpty(m0(charSequenceArr[i5]))) {
                if (charSequenceArr[i5].length() > i3) {
                    i6 = 0;
                    z5 = true;
                    break;
                }
                i6++;
                z5 = true;
            }
            i5++;
        }
        if (i6 < 1 || (this.r0 && i < 1)) {
            z = false;
        }
        if (TextUtils.isEmpty(this.h0) && TextUtils.isEmpty(this.f0) && TextUtils.isEmpty(this.g0) && !z5 && this.C1.a.size() <= 0) {
            this.w0 = true;
            z2 = true;
        } else {
            this.w0 = false;
            z2 = false;
        }
        d42 d42Var = this.d;
        if (z2 && !d42Var.J && !this.p1) {
            z4 = true;
        }
        d42Var.M = z4;
        this.m1 = z;
        d42Var.D(true);
    }

    public final void i0(b3c b3cVar, boolean z) {
        if (this.n0 != 0) {
            b3cVar.q(on6.M0(2131746736, null), on6.Q(this.n0), z, false);
        } else if (this.m0 != 0) {
            b3cVar.q(on6.M0(2131746738, null), on6.G(this.m0 / 3600, "Hours", new Object[0]), z, false);
        } else {
            b3cVar.q(on6.M0(2131746736, null), null, z, false);
        }
    }

    public final void j0(sw8 sw8Var, boolean z) {
        boolean z2;
        TLRPC.Photo photo;
        String str = sw8Var.b;
        ljd ljdVar = this.i0;
        boolean containsKey = ljdVar.c.containsKey(str);
        TLRPC.WebPage webPage = (TLRPC.WebPage) ljdVar.b.get(sw8Var.b);
        fo0 fo0Var = sw8Var.s;
        ImageReceiver imageReceiver = sw8Var.a;
        if (!containsKey && !(webPage instanceof TLRPC.TL_webPagePending)) {
            z2 = false;
        } else {
            z2 = true;
        }
        sw8Var.r.a(z2, z);
        sw8Var.n = webPage;
        if (webPage != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize x = kj4.x(photo.sizes, 40, false, null, false);
            imageReceiver.Y(qy5.f(kj4.x(webPage.photo.sizes, cm.M(36.0f), false, x, true), webPage.photo), "48_48", qy5.f(x, webPage.photo), "48_48_b", null, 0L, null, webPage, 1);
            fo0Var.a(true, z);
            return;
        }
        fo0Var.a(false, z);
        imageReceiver.f();
    }

    public final void k0() {
        if (this.w1) {
            this.T.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.T.getLayoutParams();
            layoutParams.height -= cm.M(120.0f);
            this.T.setLayoutParams(layoutParams);
            this.q1 = layoutParams.height;
            this.x1 = this.w1;
            this.w1 = false;
            d0(-cm.M(120.0f));
        }
    }

    public final void l0(android.view.View r11, defpackage.nx8 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y92.l0(android.view.View, nx8, boolean):void");
    }

    @Override
    public final boolean m() {
        if (this.p1) {
            n0(true);
            return true;
        }
        return false;
    }

    @Override
    public final void n() {
        if (!this.V && !this.p1 && !this.u1 && !this.w1) {
            o0();
        }
    }

    public final void n0(boolean z) {
        if (this.a0) {
            if (this.p1) {
                i84 i84Var = this.T;
                i84Var.T.I0();
                i84Var.M.scrollTo(0, 0);
                i84Var.C(1);
                i84Var.U.g1(0, 0);
                this.T.r(false);
                if (z) {
                    this.T.y();
                }
                this.w1 = false;
                x0(0);
            }
            if (z) {
                i84 i84Var2 = this.T;
                if (i84Var2 != null && i84Var2.getVisibility() == 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.T.getMeasuredHeight());
                    ofFloat.addUpdateListener(new d92(this, (byte) 0));
                    this.u1 = true;
                    ofFloat.addListener(new g92(this, (byte) 2));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(H1);
                    ofFloat.start();
                    return;
                }
                o0();
            }
        }
    }

    public final void o0() {
        i84 i84Var;
        r12 emojiButton;
        if (!this.p1 && (i84Var = this.T) != null && i84Var.getVisibility() != 8) {
            nx8 nx8Var = this.v1;
            if (nx8Var != null && (emojiButton = nx8Var.getEmojiButton()) != null) {
                emojiButton.j(p12.e, false);
            }
            this.T.setVisibility(8);
        }
        int i = this.q1;
        this.q1 = 0;
        if (i != 0) {
            f0();
        }
    }

    @Override
    public final boolean p() {
        return this.m1;
    }

    public final void p0(nx8 nx8Var, boolean z) {
        co9 W;
        if (this.a0 && z) {
            if (this.v1 == nx8Var && this.p1 && this.w1) {
                k0();
                this.p1 = false;
            }
            nx8 nx8Var2 = this.v1;
            this.v1 = nx8Var;
            nx8Var.setEmojiButtonVisibility(true);
            r12 emojiButton = nx8Var.getEmojiButton();
            p12 p12Var = p12.e;
            emojiButton.j(p12Var, false);
            a7c a7cVar = this.O;
            View I = a7cVar.I(nx8Var);
            if (I == null) {
                W = null;
            } else {
                W = a7cVar.W(I);
            }
            p92 p92Var = this.R;
            if (p92Var != null) {
                p92Var.f();
                if (W != null) {
                    View view = W.a;
                    if ((view instanceof nx8) && p92Var.getDelegate() != view) {
                        p92Var.setDelegate((nx8) view);
                    }
                }
            }
            if (nx8Var2 != null && nx8Var2 != nx8Var) {
                if (this.p1) {
                    k0();
                    n0(false);
                    t0();
                }
                nx8Var2.setEmojiButtonVisibility(false);
                nx8Var2.getEmojiButton().j(p12Var, false);
            }
        }
    }

    @Override
    public final boolean q() {
        i84 i84Var = this.T;
        if (i84Var != null && i84Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void q0(nx8 nx8Var) {
        this.v1 = nx8Var;
        if (this.p1) {
            k0();
            t0();
            return;
        }
        x0(1);
    }

    @Override
    public final int r() {
        return 1;
    }

    public final void r0(int i) {
        int i2;
        this.B1 = i;
        e eVar = this.d.n1;
        this.C1.b(i);
        if (i != -2 && i != -3) {
            i2 = 41026;
        } else {
            i2 = 74;
        }
        this.z1 = u0(eVar, i2, new a92(this, i, (byte) 0), new fq1(this, (byte) 26));
    }

    @Override
    public final void requestLayout() {
        if (this.x0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final boolean s() {
        if (this.p1) {
            n0(true);
            return true;
        } else if (!g0()) {
            return true;
        } else {
            return false;
        }
    }

    public final void s0(int i) {
        d42 d42Var;
        e eVar;
        ww8 ww8Var = this.C1;
        if (ww8Var.b(i) != null) {
            nw8 b = ww8Var.b(i);
            if (b != null && (d42Var = this.d) != null && (eVar = d42Var.n1) != null) {
                Activity parentActivity = eVar.getParentActivity();
                if (b instanceof rw8) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(((rw8) b).b);
                    PhotoViewer.q0().T1(parentActivity, null, null);
                    PhotoViewer.q0().o1(arrayList, 0, 14, false, new h92(this, i), null);
                    return;
                }
                int i2 = 0;
                if (b instanceof xw8) {
                    xw8 xw8Var = (xw8) b;
                    n03.e().m(parentActivity);
                    n03.e().l(new rd(this, i, (byte) 4));
                    n03 e = n03.e();
                    TLRPC.Document document = xw8Var.b;
                    if (ug7.M2(document)) {
                        i2 = 2;
                    }
                    e.j(document, null, "", null, null, i2, false, xw8Var.c, this.c, 200);
                    return;
                } else if (b instanceof qw8) {
                    qw8 qw8Var = (qw8) b;
                    String str = qw8Var.d;
                    A0(i, new kq1(str, cm.j0(qw8Var.e, true, true) + " " + qw8Var.f, (byte) 1), cm.M(240.0f), cm.M(60.0f));
                    return;
                } else if (b instanceof vw8) {
                    vw8 vw8Var = (vw8) b;
                    TLRPC.Document F0 = vw8Var.b.F0();
                    String y1 = ug7.y1(F0);
                    A0(i, new q(y1, ug7.w1(F0) + " - " + on6.R((int) ug7.H0(F0)), vw8Var, (byte) 1), cm.M(240.0f), cm.M(60.0f));
                    return;
                } else if (b instanceof uw8) {
                    A0(i, new f42((uw8) b, (byte) 1), cm.M(300.0f), (cm.M(300.0f) * 9) / 16);
                    return;
                } else if (b instanceof sw8) {
                    sw8 sw8Var = (sw8) b;
                    ek.d0(getContext(), this.c, sw8Var.b, sw8Var.n, new a92(this, i, (byte) 1), new b92(this, i, (byte) 0));
                    return;
                } else {
                    r0(i);
                    return;
                }
            }
            return;
        }
        r0(i);
    }

    public void setDelegate(x92 x92Var) {
        this.y0 = x92Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void t0() {
        int i;
        nx8 nx8Var = this.v1;
        d42 d42Var = this.d;
        if (nx8Var != null) {
            this.U = true;
            EditTextBoldCursor editField = nx8Var.getEditField();
            editField.requestFocus();
            d42Var.v(editField);
        }
        if (cm.D) {
            i = 0;
        } else {
            i = 2;
        }
        x0(i);
        if (!cm.D && !this.t1 && !cm.E && !d42Var.m()) {
            this.V = true;
            o1 o1Var = this.j1;
            cm.r(o1Var);
            cm.g3(o1Var, 100L);
        }
    }

    @Override
    public final void updateColors() {
        try {
            this.y1.setColor(j6c.u0(j6c.Ql, this.c));
            B0();
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void v0(int i, nw8 nw8Var) {
        int i2;
        ww8 ww8Var = this.C1;
        if (nw8Var != null) {
            ww8Var.a.put(i, nw8Var);
        } else {
            ww8Var.a.remove(i);
        }
        if (i == -2) {
            i2 = this.C0;
        } else if (i == -3) {
            i2 = this.E0;
        } else {
            int i3 = this.I0;
            if (i3 >= 0 && i >= 0 && i < this.e0) {
                i2 = i + i3;
            } else {
                i2 = -1;
            }
        }
        if (i2 >= 0) {
            co9 N = this.O.N(i2);
            if (N != null) {
                View view = N.a;
                if (view instanceof nx8) {
                    ((nx8) view).e.a(nw8Var, true);
                }
            }
            this.N.g(i2);
        }
        if (nw8Var instanceof sw8) {
            sw8 sw8Var = (sw8) nw8Var;
            String str = sw8Var.b;
            ai2 ai2Var = new ai2(this, nw8Var, (byte) 9);
            ljd ljdVar = this.i0;
            HashMap hashMap = ljdVar.c;
            HashMap hashMap2 = ljdVar.b;
            if (hashMap2.containsKey(str)) {
                ai2Var.a((TLRPC.WebPage) hashMap2.get(str), null);
            } else {
                boolean containsKey = hashMap.containsKey(str);
                ArrayList arrayList = (ArrayList) hashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashMap.put(str, arrayList);
                }
                arrayList.add(ai2Var);
                if (!containsKey) {
                    TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                    getwebpagepreview.message = str;
                    ConnectionsManager.getInstance(ljdVar.a).sendRequestTyped(getwebpagepreview, new tc((byte) 0), new tm7(ljdVar, str, (byte) 21));
                }
            }
            j0(sw8Var, false);
        }
        h0();
    }

    @Override
    public final void w() {
        this.W = true;
        d42 d42Var = this.d;
        d42Var.B2.r.remove(this);
        v18.f(d42Var.Q2).n(this, v18.y0);
        if (this.a0) {
            v18.e().n(this, v18.n4);
            i84 i84Var = this.T;
            if (i84Var != null) {
                d42Var.B2.removeView(i84Var);
            }
        }
    }

    public final void w0(int r5, android.view.View r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y92.w0(int, android.view.View):void");
    }

    public final void x0(int i) {
        boolean z;
        int i2;
        nx8 nx8Var;
        if (this.a0) {
            r12 r12Var = null;
            d42 d42Var = this.d;
            if (i == 1) {
                i84 i84Var = this.T;
                if (i84Var != null && i84Var.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                i84 i84Var2 = this.T;
                if (i84Var2 != null && i84Var2.g1 != ztc.w0) {
                    d42Var.B2.removeView(i84Var2);
                    this.T = null;
                    i84Var2 = null;
                }
                if (i84Var2 == null) {
                    i84 i84Var3 = new i84(null, true, false, false, getContext(), true, null, null, true, this.c, false, false);
                    this.T = i84Var3;
                    i84Var3.c = 3;
                    i84Var3.A0 = false;
                    i84Var3.z2 = false;
                    i84Var3.setShouldDrawBackground(false);
                    i84 i84Var4 = this.T;
                    i84Var4.Y0 = false;
                    i84Var4.setVisibility(8);
                    if (d42Var.m()) {
                        this.T.setForseMultiwindowLayout(true);
                    }
                    this.T.setDelegate(new f92(this));
                    d42Var.B2.addView(this.T);
                    this.T.setBottomInset(d42Var.W.e);
                }
                this.T.setVisibility(0);
                this.p1 = true;
                i84 i84Var5 = this.T;
                if (this.r1 <= 0) {
                    if (d42Var.m()) {
                        this.r1 = cm.M(150.0f);
                    } else {
                        this.r1 = ep7.d1().getInt("kbd_height", cm.M(200.0f));
                    }
                }
                if (this.s1 <= 0) {
                    if (d42Var.m()) {
                        this.s1 = cm.M(150.0f);
                    } else {
                        this.s1 = ep7.d1().getInt("kbd_height_land3", cm.M(200.0f));
                    }
                }
                if (d42Var.o()) {
                    i2 = this.s1;
                } else {
                    i2 = this.r1;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) i84Var5.getLayoutParams();
                layoutParams.height = d42Var.W.e + i2;
                i84Var5.setLayoutParams(layoutParams);
                if (!cm.E && !d42Var.m() && (nx8Var = this.v1) != null) {
                    d42Var.j(nx8Var.getEditField());
                }
                this.q1 = i2;
                f0();
                d42Var.B2.requestLayout();
                nx8 nx8Var2 = this.v1;
                if (nx8Var2 != null) {
                    r12Var = nx8Var2.getEmojiButton();
                }
                if (r12Var != null) {
                    r12Var.j(p12.d, true);
                }
                if (!z && !this.t1) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.q1, 0.0f);
                    ofFloat.addUpdateListener(new d92(this, (byte) 1));
                    ofFloat.addListener(new g92(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(H1);
                    ofFloat.start();
                    return;
                }
                return;
            }
            nx8 nx8Var3 = this.v1;
            if (nx8Var3 != null) {
                r12Var = nx8Var3.getEmojiButton();
            }
            if (r12Var != null) {
                r12Var.j(p12.e, true);
            }
            i84 i84Var6 = this.T;
            if (i84Var6 != null) {
                this.p1 = false;
                this.w1 = false;
                if (cm.D || cm.E) {
                    i84Var6.setVisibility(8);
                }
            }
            if (i == 0) {
                this.q1 = 0;
            }
            f0();
            d42Var.B2.requestLayout();
        }
    }

    public final void y0(int i) {
        co9 N = this.O.N(this.I0 + i);
        if (N != null) {
            View view = N.a;
            if (view instanceof nx8) {
                nx8 nx8Var = (nx8) view;
                if (nx8Var.getTop() > cm.M(40.0f)) {
                    p92 p92Var = this.R;
                    if (p92Var != null) {
                        p92Var.f();
                    }
                    String M0 = on6.M0(2131746788, null);
                    qr5 qr5Var = this.S;
                    qr5Var.setText(M0);
                    qr5Var.c(nx8Var.getCheckBox());
                    ImageView imageView = qr5Var.b;
                    imageView.setTranslationX(imageView.getTranslationX() + cm.M(48.0f));
                    qr5Var.setTranslationY(qr5Var.getTranslationY() + cm.M(10.0f));
                }
            }
        }
    }

    @Override
    public final boolean z() {
        if (!g0()) {
            return false;
        }
        return true;
    }
}
