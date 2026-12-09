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
public final class x82 extends t22 implements fwb, gva, zu7 {
    public static final t63 E1 = zc2.V;
    public int A0;
    public Drawable A1;
    public int B0;
    public Drawable B1;
    public int C0;
    public int C1;
    public int D0;
    public int D1;
    public int E0;
    public int F0;
    public int G0;
    public int H0;
    public int I0;
    public final boolean J;
    public int J0;
    public final a40 K;
    public int K0;
    public final dxb L;
    public int L0;
    public final n82 M;
    public int M0;
    public final h42 N;
    public int N0;
    public final p82 O;
    public int O0;
    public final zl5 P;
    public int P0;
    public a54 Q;
    public int Q0;
    public boolean R;
    public int R0;
    public boolean S;
    public int S0;
    public boolean T;
    public int T0;
    public final boolean U;
    public int U0;
    public final int V;
    public int V0;
    public final CharSequence[] W;
    public int W0;
    public int X0;
    public final tlc Y0;
    public final tlc Z0;
    public final boolean[] a0;
    public final tlc[] a1;
    public int b0;
    public final ArrayList b1;
    public Editable c0;
    public int c1;
    public Editable d0;
    public int d1;
    public Editable e0;
    public final int e1;
    public final f7d f0;
    public final int[] f1;
    public boolean g0;
    public final p1 g1;
    public boolean h0;
    public boolean h1;
    public boolean i0;
    public int i1;
    public int j0;
    public boolean j1;
    public int k0;
    public int k1;
    public boolean l0;
    public boolean l1;
    public boolean m0;
    public boolean m1;
    public boolean n0;
    public int n1;
    public boolean o0;
    public int o1;
    public boolean p0;
    public int p1;
    public final boolean q0;
    public boolean q1;
    public boolean r0;
    public boolean r1;
    public boolean s0;
    public aq8 s1;
    public boolean t0;
    public boolean t1;
    public boolean u0;
    public boolean u1;
    public w82 v0;
    public final Paint v1;
    public int w0;
    public o51 w1;
    public boolean x0;
    public de x1;
    public int y0;
    public int y1;
    public int z0;
    public final jp8 z1;

    public x82(f32 f32Var, Context context, boolean z, iwb iwbVar, Boolean bool) {
        super(f32Var, iwbVar, context);
        this.b0 = 1;
        this.g0 = true;
        this.h0 = true;
        this.i0 = true;
        this.n0 = true;
        this.r0 = true;
        this.s0 = true;
        this.w0 = -1;
        tlc tlcVar = new tlc(this);
        this.Y0 = tlcVar;
        tlc tlcVar2 = new tlc(this);
        this.Z0 = tlcVar2;
        this.a1 = new tlc[]{tlcVar, tlcVar2};
        ArrayList arrayList = new ArrayList();
        this.b1 = arrayList;
        this.f1 = new int[]{3600, 10800, 28800, 86400, 259200};
        this.g1 = new p1(this, (byte) 19);
        this.h1 = false;
        this.i1 = -1;
        this.t1 = false;
        this.u1 = false;
        Paint paint = new Paint(1);
        this.v1 = paint;
        this.z1 = new jp8();
        this.J = z;
        int answersMaxCount = getAnswersMaxCount();
        this.V = answersMaxCount;
        this.W = new CharSequence[answersMaxCount];
        this.a0 = new boolean[answersMaxCount];
        boolean p = njc.h(k5.a(this.d.N2).a).p();
        this.U = p;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            this.o0 = booleanValue;
            this.q0 = booleanValue;
            boolean z2 = !booleanValue;
            this.i0 = z2;
            this.g0 = z2;
        }
        B0();
        paint.setColor(nwb.w0(nwb.Wl, this.c));
        this.d.y2.r.add(this);
        a40 a40Var = new a40(this, context, (byte) 1);
        this.K = a40Var;
        dxb dxbVar = new dxb(context, null, (byte) 3);
        this.L = dxbVar;
        setBlur3Capture(dxbVar);
        this.r = true;
        this.n = true;
        n82 n82Var = new n82(this);
        this.M = n82Var;
        dxbVar.setItemAnimator(n82Var);
        arrayList.clear();
        n82Var.m = false;
        n82Var.C = false;
        n82Var.o(t63.h);
        n82Var.n(350L);
        dxbVar.setClipToPadding(false);
        dxbVar.setVerticalScrollBarEnabled(false);
        dxbVar.setSections(true);
        h42 h42Var = new h42(this, bm.M(65.0f) + this.d.T.c, dxbVar, (byte) 3);
        this.N = h42Var;
        dxbVar.setLayoutManager(h42Var);
        h42Var.O = true;
        new c06(new a30(this, (byte) 3)).h(dxbVar);
        addView(dxbVar, k1f.e(-1, -1, 51));
        dxbVar.setPreserveFocusAfterLayout(true);
        dxbVar.setAdapter(a40Var);
        dxbVar.setOnItemClickListener(new e82(this, iwbVar, f32Var, context));
        dxbVar.setOnScrollListener(new y(this, (byte) 22));
        zl5 zl5Var = new zl5(context, 4);
        this.P = zl5Var;
        zl5Var.setAlpha(0.0f);
        zl5Var.setVisibility(4);
        addView(zl5Var, k1f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        this.e1 = xi7.s1(this.d.N2).n4.W.f();
        this.f0 = new f7d(this.d.N2);
        dv7.f(this.d.N2).b(this, dv7.y0);
        if (p) {
            dv7.e().b(this, dv7.n4);
            ?? nnbVar = new nnb(context, this.d.N2, null, iwbVar);
            this.O = nnbVar;
            nnbVar.E = true;
            nnbVar.F = true;
            nnbVar.setHorizontalPadding(bm.M(24.0f));
            addView((View) nnbVar, k1f.e(-2, 160, 51));
        }
        h0();
    }

    private int getAnswersMaxCount() {
        if (this.J) {
            return getMessagesController().n4.I3.f();
        }
        return getMessagesController().n4.T.f();
    }

    private int getCurrentAccount() {
        f32 f32Var = this.d;
        if (f32Var != null) {
            return f32Var.N2;
        }
        return njc.t0;
    }

    private xi7 getMessagesController() {
        return xi7.s1(getCurrentAccount());
    }

    public static CharSequence m0(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return charSequence;
        }
        CharSequence p1 = bm.p1(charSequence);
        while (TextUtils.indexOf(p1, "\n\n\n") >= 0) {
            p1 = TextUtils.replace(p1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        while (TextUtils.indexOf(p1, "\n\n\n") == 0) {
            p1 = TextUtils.replace(p1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        return p1;
    }

    public static o51 u0(e eVar, int i, glc glcVar, wj1 wj1Var) {
        if (eVar == null) {
            return null;
        }
        o51 o51Var = new o51(eVar.getContext(), eVar, eVar.getResourceProvider(), wj1Var);
        o51Var.d3 = new k82(o51Var, glcVar, eVar);
        o51Var.e3 = new l82(glcVar, o51Var);
        o51Var.p1.getClass();
        ChatAttachAlertPhotoLayout.x0();
        o51Var.X0(1, true);
        o51Var.a0(i);
        o51Var.v4 = new c82(glcVar, (byte) 0);
        o51Var.Y0 = new m82(o51Var, glcVar, eVar);
        o51Var.Z0 = new q11(glcVar, o51Var, (byte) 29);
        o51Var.v0();
        o51Var.v(true, false);
        o51Var.show();
        return o51Var;
    }

    public final void A0() {
        iwb iwbVar = this.c;
        try {
            int w0 = nwb.w0(nwb.N6, iwbVar);
            int w02 = nwb.w0(nwb.k7, iwbVar);
            if (w0 != this.C1 || w02 != this.D1) {
                this.C1 = w0;
                this.D1 = w02;
                Drawable drawable = this.A1;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = this.B1;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY));
                }
                dxb dxbVar = this.L;
                if (dxbVar != null) {
                    for (int i = 0; i < dxbVar.getChildCount(); i++) {
                        View childAt = dxbVar.getChildAt(i);
                        if (childAt instanceof gtb) {
                            childAt.invalidate();
                        }
                    }
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void B() {
        this.d.F(true);
    }

    public final void B0() {
        boolean z;
        int i;
        this.A0 = -1;
        this.B0 = -1;
        this.C0 = -1;
        this.R0 = -1;
        this.N0 = -1;
        this.T0 = -1;
        this.U0 = -1;
        this.V0 = -1;
        this.W0 = -1;
        this.O0 = -1;
        this.Q0 = -1;
        this.P0 = -1;
        this.S0 = -1;
        tlc tlcVar = this.Y0;
        tlcVar.b = -1;
        tlc tlcVar2 = this.Z0;
        tlcVar2.b = -1;
        this.X0 = -1;
        this.K0 = -1;
        this.L0 = -1;
        this.G0 = -1;
        this.F0 = -1;
        this.J0 = -1;
        this.z0 = -1;
        this.x0 = true;
        int i2 = 3;
        this.c1 = 3;
        this.y0 = 2;
        boolean z2 = this.J;
        if (!z2) {
            this.c1 = 4;
            this.z0 = 3;
            i2 = 4;
        }
        int i3 = i2 + 1;
        this.D0 = i2;
        int i4 = i2 + 2;
        this.c1 = i4;
        this.E0 = i3;
        int i5 = this.b0;
        if (i5 != 0) {
            this.F0 = i4;
            i4 += i5;
            this.c1 = i4;
        }
        if (i5 != this.W.length) {
            int i6 = i4 + 1;
            this.c1 = i6;
            this.G0 = i4;
            i4 = i6;
        }
        this.H0 = i4;
        int i7 = i4 + 2;
        this.c1 = i7;
        this.I0 = i4 + 1;
        if (z2) {
            i = i4 + 3;
            this.c1 = i;
            this.L0 = i7;
            if (this.s0) {
                int i8 = i4 + 4;
                this.c1 = i8;
                this.K0 = i;
                i = i8;
            }
        } else {
            TLRPC.Chat chat = ((kw1) this.d.k1).e;
            if (we2.T(chat) && !chat.megagroup) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                int i9 = this.c1;
                this.c1 = i9 + 1;
                this.N0 = i9;
            } else {
                this.m0 = true;
            }
            int i10 = this.c1;
            int i11 = i10 + 1;
            this.c1 = i11;
            this.R0 = i10;
            if (!z) {
                int i12 = i10 + 2;
                this.c1 = i12;
                this.O0 = i11;
                i11 = i12;
            } else {
                this.i0 = false;
            }
            this.P0 = i11;
            this.Q0 = i11 + 1;
            int i13 = i11 + 3;
            this.c1 = i13;
            this.S0 = i11 + 2;
            if (z) {
                tlcVar.b = i13;
                i13 = i11 + 5;
                this.c1 = i13;
                tlcVar2.b = i11 + 4;
                if (tlcVar2.a) {
                    int i14 = i11 + 6;
                    this.c1 = i14;
                    this.X0 = i13;
                    i13 = i14;
                }
            }
            int i15 = i13 + 1;
            this.c1 = i15;
            this.T0 = i13;
            if (this.j0 != 0 || this.k0 != 0) {
                this.U0 = i15;
                int i16 = i13 + 3;
                this.V0 = i13 + 2;
                int i17 = i13 + 4;
                this.c1 = i17;
                this.W0 = i16;
                i15 = i17;
            }
            i = i15 + 1;
            this.c1 = i;
            this.J0 = i15;
            if (this.o0) {
                this.A0 = i;
                int i18 = i15 + 3;
                this.B0 = i15 + 2;
                int i19 = i15 + 4;
                this.c1 = i19;
                this.C0 = i18;
                i = i19;
            }
        }
        this.c1 = i + 1;
        this.M0 = i;
    }

    @Override
    public final void E(float f) {
        this.d.F(true);
    }

    @Override
    public final void I(boolean z) {
        p82 p82Var;
        if (!z && (p82Var = this.O) != null && !this.m1) {
            p82Var.f();
        }
    }

    @Override
    public final void J(int i) {
        int i2;
        boolean z;
        if (i == 40) {
            boolean z2 = this.J;
            int i3 = 0;
            int i4 = 1;
            f32 f32Var = this.d;
            CharSequence[] charSequenceArr = this.W;
            if (z2) {
                CharSequence[] charSequenceArr2 = {m0(this.c0)};
                int i5 = f32Var.N2;
                ArrayList<TLRPC.MessageEntity> Y = dy6.d0(i5).Y(charSequenceArr2, true, true);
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
                boolean z3 = this.s0;
                if (z3 && this.r0) {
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
                        ArrayList<TLRPC.MessageEntity> Y2 = dy6.d0(i5).Y(charSequenceArr3, true, true);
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
                dk.X(i5, f32Var.k0(), f32Var.f0() + 1, new rd(this, (kw1) f32Var.k1, tL_messageMediaToDo, (byte) 13));
                return;
            }
            boolean z4 = this.o0;
            dxb dxbVar = this.L;
            boolean[] zArr = this.a0;
            if (z4 && !this.j1) {
                int i9 = 0;
                while (i3 < zArr.length) {
                    if (!TextUtils.isEmpty(m0(charSequenceArr[i3])) && zArr[i3]) {
                        i9++;
                    }
                    i3++;
                }
                if (i9 <= 0) {
                    for (int i10 = this.F0; i10 < this.F0 + this.b0; i10++) {
                        ig9 L = dxbVar.L(i10);
                        if (L != null) {
                            View view = L.a;
                            if (view instanceof aq8) {
                                aq8 aq8Var = (aq8) view;
                                if (aq8Var.getTop() > bm.M(40.0f)) {
                                    p82 p82Var = this.O;
                                    if (p82Var != null) {
                                        p82Var.f();
                                    }
                                    String M0 = kh6.M0(2131746821, null);
                                    zl5 zl5Var = this.P;
                                    zl5Var.setText(M0);
                                    zl5Var.c(aq8Var.getCheckBox());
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
                jp8 jp8Var = this.z1;
                if (i11 < length) {
                    if (TextUtils.isEmpty(m0(charSequenceArr[i11])) && jp8Var.b(i11) != null) {
                        this.h1 = true;
                        this.i1 = i11;
                        dxbVar.C0(this.F0 + i11);
                        return;
                    }
                    i11++;
                } else {
                    CharSequence[] charSequenceArr4 = {m0(this.c0)};
                    int i12 = f32Var.N2;
                    ArrayList<TLRPC.MessageEntity> Y3 = dy6.d0(i12).Y(charSequenceArr4, true, true);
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
                    tL_poll.multiple_choice = this.n0;
                    tL_poll.quiz = this.o0;
                    tL_poll.public_voters = !this.m0;
                    tL_poll.open_answers = this.i0;
                    tL_poll.revoting_disabled = !this.g0;
                    tL_poll.shuffle_answers = this.h0;
                    tL_poll.subscribers_only = this.Y0.a;
                    if (this.Z0.a) {
                        ArrayList arrayList = this.b1;
                        if (!arrayList.isEmpty()) {
                            TLRPC.Poll poll = tL_messageMediaPoll.poll;
                            poll.flags |= 4096;
                            poll.countries_iso2.addAll(arrayList);
                        }
                    }
                    TLRPC.Poll poll2 = tL_messageMediaPoll.poll;
                    poll2.creator = true;
                    int i14 = this.j0;
                    if (i14 != 0) {
                        poll2.hide_results_until_close = this.l0;
                        poll2.close_period = i14;
                        poll2.flags |= 16;
                    } else {
                        int i15 = this.k0;
                        if (i15 != 0) {
                            poll2.hide_results_until_close = this.l0;
                            poll2.close_date = i15;
                            poll2.flags |= 32;
                        }
                    }
                    poll2.question = new TLRPC.TL_textWithEntities();
                    tL_messageMediaPoll.poll.question.text = charSequence3.toString();
                    tL_messageMediaPoll.poll.question.entities = Y3;
                    ArrayList arrayList2 = new ArrayList(this.V);
                    int i16 = 0;
                    while (i16 < charSequenceArr.length) {
                        if (TextUtils.isEmpty(m0(charSequenceArr[i16]))) {
                            jp8Var.h(tL_messageMediaPoll.poll.answers.size());
                            i2 = i3;
                        } else {
                            CharSequence[] charSequenceArr5 = new CharSequence[i4];
                            charSequenceArr5[i3] = m0(charSequenceArr[i16]);
                            ArrayList<TLRPC.MessageEntity> Y4 = dy6.d0(i12).Y(charSequenceArr5, i4, i4);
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
                            if ((this.n0 || this.o0) && zArr[i16]) {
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
                    CharSequence m0 = m0(this.e0);
                    if (m0 != null) {
                        tL_messageMediaPoll.results.solution = m0.toString();
                        CharSequence[] charSequenceArr6 = new CharSequence[1];
                        charSequenceArr6[i19] = m0;
                        ArrayList<TLRPC.MessageEntity> Y5 = dy6.d0(i12).Y(charSequenceArr6, true, true);
                        if (Y5 != null && !Y5.isEmpty()) {
                            tL_messageMediaPoll.results.solution_entities = Y5;
                        }
                        if (!TextUtils.isEmpty(tL_messageMediaPoll.results.solution)) {
                            tL_messageMediaPoll.results.flags |= 16;
                        }
                    }
                    dk.X(i12, f32Var.k0(), f32Var.f0() + 1, new tv0(this, (kw1) f32Var.k1, tL_messageMediaPoll, arrayList2, (byte) 6));
                    return;
                }
            }
        }
    }

    @Override
    public final void L() {
        a40 a40Var = this.K;
        if (a40Var != null) {
            a40Var.f();
        }
        if (this.U) {
            n0(false);
            p82 p82Var = this.O;
            if (p82Var != null) {
                p82Var.f();
            }
            aq8 aq8Var = this.s1;
            if (aq8Var != null) {
                aq8Var.setEmojiButtonVisibility(false);
                this.s1.getTextView().clearFocus();
                bm.w1(this.s1.getEditField());
            }
        }
    }

    @Override
    public final void M(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        int M;
        f0();
        if (this.U) {
            int M2 = bm.M(50.0f);
            f32 f32Var = this.d;
            if (i > M2 && this.q1 && !bm.E && !f32Var.m()) {
                if (z) {
                    this.p1 = i;
                    xi7.d1().edit().putInt("kbd_height_land3", this.p1).commit();
                } else {
                    this.o1 = i;
                    xi7.d1().edit().putInt("kbd_height", this.o1).commit();
                }
            }
            if (this.m1) {
                if (z) {
                    i2 = this.p1;
                } else {
                    i2 = this.o1;
                }
                if (this.t1) {
                    i2 += bm.M(120.0f);
                }
                int i3 = i2 + f32Var.T.e;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
                int i4 = layoutParams.width;
                int i5 = f32Var.g0;
                if (i4 != i5 || layoutParams.height != i3 || this.u1 != this.t1) {
                    layoutParams.width = i5;
                    layoutParams.height = i3;
                    this.Q.setLayoutParams(layoutParams);
                    this.n1 = layoutParams.height;
                    f0();
                    f32Var.y2.requestLayout();
                    boolean z4 = this.u1;
                    if (z4 != this.t1) {
                        if (z4) {
                            M = -bm.M(120.0f);
                        } else {
                            M = bm.M(120.0f);
                        }
                        d0(M);
                    }
                    this.u1 = this.t1;
                }
            }
            if (this.k1 != i || this.l1 != z) {
                this.k1 = i;
                this.l1 = z;
                boolean z5 = this.q1;
                aq8 aq8Var = this.s1;
                if (aq8Var != null) {
                    if (aq8Var.getEditField().isFocused() && ((f32Var.G || this.R) && i > 0)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.q1 = z2;
                } else {
                    this.q1 = false;
                    z2 = false;
                }
                if (z2 && this.m1) {
                    x0(0);
                }
                if (this.n1 != 0 && !(z3 = this.q1) && z3 != z5 && !this.m1) {
                    this.n1 = 0;
                    f0();
                    f32Var.y2.requestLayout();
                }
                if (this.q1 && this.S) {
                    this.S = false;
                    bm.r(this.g1);
                }
            }
        }
    }

    @Override
    public final void N(int i, int i2) {
        int i3;
        int M;
        boolean z;
        boolean z2 = this.t1;
        f32 f32Var = this.d;
        if (z2) {
            M = bm.M(52.0f);
            f32Var.J = false;
        } else {
            if (f32Var.l()) {
                i3 = (int) (i2 / 3.5f);
            } else {
                i3 = (i2 / 5) << 1;
            }
            M = i3 - bm.M(13.0f);
            if (M < 0) {
                M = 0;
            }
            if (this.t0 && !f32Var.G && !this.m1) {
                z = true;
            } else {
                z = false;
            }
            f32Var.J = z;
        }
        int i4 = M + f32Var.T.c;
        this.u0 = true;
        int i5 = this.d1;
        dxb dxbVar = this.L;
        if (i5 != i4 || dxbVar.getPaddingBottom() != this.f) {
            this.d1 = i4;
            dxbVar.x1(0, 0, 0, this.f);
            dxbVar.setItemAnimator(null);
            this.K.g(0);
        }
        this.u0 = false;
    }

    @Override
    public final void T(t22 t22Var) {
        f32 f32Var = this.d;
        try {
            f32Var.h2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.J) {
            setHeaderTitle(kh6.M0(2131743640, null));
        } else if (this.q0) {
            setHeaderTitle(kh6.M0(2131747999, null));
        } else {
            setHeaderTitle(kh6.M0(2131748000, null));
        }
        f32Var.F(true);
        this.N.g1(0, 0);
    }

    @Override
    public final void V() {
        this.L.C0(1);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.Xl));
        hashSet.add(Integer.valueOf(nwb.d7));
        hashSet.add(Integer.valueOf(nwb.i6));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.Ki));
        hashSet.add(Integer.valueOf(nwb.H6));
        hashSet.add(Integer.valueOf(nwb.A6));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.B6));
        hashSet.add(Integer.valueOf(nwb.a7));
        hashSet.add(Integer.valueOf(nwb.b7));
    }

    public final void c0() {
        p82 p82Var = this.O;
        if (p82Var != null) {
            p82Var.setDelegate(null);
            p82Var.f();
        }
        this.L.setItemAnimator(this.M);
        int i = this.b0;
        this.a0[i] = false;
        int i2 = i + 1;
        this.b0 = i2;
        int length = this.W.length;
        a40 a40Var = this.K;
        if (i2 == length) {
            a40Var.s(this.G0);
        }
        a40Var.i(this.G0);
        B0();
        this.w0 = (this.F0 + this.b0) - 1;
        a40Var.g(this.H0);
        a40Var.g(this.M0);
    }

    public final void d0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new co1(this, f, (byte) 3));
        ofFloat.addListener(new g82(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(E1);
        ofFloat.start();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.WebPage webPage;
        if (i == dv7.y0) {
            wn6 wn6Var = (wn6) objArr[0];
            for (Map.Entry entry : this.f0.b.entrySet()) {
                if (entry.getValue() != null && (webPage = (TLRPC.WebPage) wn6Var.f(((TLRPC.WebPage) entry.getValue()).id)) != null) {
                    entry.setValue(webPage);
                }
            }
            jp8 jp8Var = this.z1;
            int size = jp8Var.a.size();
            for (int i3 = 0; i3 < size; i3++) {
                ap8 ap8Var = (ap8) jp8Var.a.get(i3);
                if (ap8Var instanceof fp8) {
                    j0((fp8) ap8Var, true);
                }
            }
        } else if (i == dv7.n4) {
            a54 a54Var = this.Q;
            if (a54Var != null) {
                a54Var.Q.m1();
            }
            aq8 aq8Var = this.s1;
            if (aq8Var != null) {
                int currentTextColor = aq8Var.getEditField().getCurrentTextColor();
                this.s1.getEditField().setTextColor(-1);
                this.s1.getEditField().setTextColor(currentTextColor);
            }
        }
    }

    public final void e0() {
        boolean z;
        if (!this.o0 && !this.m0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.i0 = false;
        }
        int i = this.O0;
        if (i < 0) {
            return;
        }
        ig9 L = this.L.L(i);
        if (L == null) {
            this.K.g(this.O0);
            return;
        }
        yp8 yp8Var = (yp8) L.a;
        if (!z) {
            yp8Var.setChecked(false);
        }
        yp8Var.getCheckBox().a.a(!z, true);
    }

    public final void f0() {
        if (this.R && this.d.G) {
            this.R = false;
        }
    }

    public final boolean g0() {
        boolean z;
        int i;
        int i2;
        if (TextUtils.isEmpty(m0(this.c0)) && TextUtils.isEmpty(m0(this.d0)) && TextUtils.isEmpty(m0(this.e0)) && this.z1.a.size() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            for (int i3 = 0; i3 < this.b0 && (z = TextUtils.isEmpty(m0(this.W[i3]))); i3++) {
            }
        }
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.d.k1.getParentActivity());
            boolean z2 = this.J;
            if (z2) {
                i = 2131752541;
            } else {
                i = 2131752547;
            }
            String M0 = kh6.M0(i, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            if (z2) {
                i2 = 2131752542;
            } else {
                i2 = 2131752548;
            }
            deVar.U = kh6.M0(i2, null);
            alertDialog$Builder.j(kh6.M0(2131747246, null), new vd(this) {
                public final x82 b;

                {
                    this.b = this;
                }

                @Override
                public final void m(de deVar2, int i4) {
                    byte b = r2;
                    x82 x82Var = this.b;
                    switch (b) {
                        case 0:
                            x82Var.d.dismiss();
                            return;
                        default:
                            x82Var.d.D0();
                            return;
                    }
                }
            });
            alertDialog$Builder.g(kh6.M0(2131752563, null), new vd(this) {
                public final x82 b;

                {
                    this.b = this;
                }

                @Override
                public final void m(de deVar2, int i4) {
                    byte b = r2;
                    x82 x82Var = this.b;
                    switch (b) {
                        case 0:
                            x82Var.d.dismiss();
                            return;
                        default:
                            x82Var.d.D0();
                            return;
                    }
                }
            });
            deVar.setOnCancelListener(new lt0(this, (byte) 5));
            deVar.O = new o1(this, (byte) 16);
            this.x1 = alertDialog$Builder.o();
        }
        return z;
    }

    @Override
    public int getButtonsHideOffset() {
        return bm.M(70.0f);
    }

    @Override
    public int getCurrentItemTop() {
        View childAt;
        ig9 U;
        int i;
        dxb dxbVar = this.L;
        if (dxbVar.getChildCount() <= 1 || (childAt = dxbVar.getChildAt(1)) == null) {
            return Integer.MAX_VALUE;
        }
        View G = dxbVar.G(childAt);
        if (G == null) {
            U = null;
        } else {
            U = dxbVar.U(G);
        }
        re9 re9Var = (re9) U;
        int y = (((int) childAt.getY()) - this.d.T.c) - bm.M(20.0f);
        if (y > 0 && re9Var != null && re9Var.b() == 1) {
            i = y;
        } else {
            i = 0;
        }
        if (y < 0 || re9Var == null || re9Var.b() != 1) {
            y = i;
        }
        return bm.M(25.0f) + y;
    }

    public int getEmojiPadding() {
        return this.n1;
    }

    @Override
    public int getFirstOffset() {
        return bm.M(17.0f) + getListTopPadding();
    }

    @Override
    public a32 getHeaderSpec() {
        a32 headerSpec = super.getHeaderSpec();
        headerSpec.c = headerSpec.a;
        return headerSpec;
    }

    @Override
    public int getListTopPadding() {
        return this.d1;
    }

    @Override
    public int getOwnEmojiPadding() {
        return getEmojiPadding();
    }

    @Override
    public View getOwnEmojiPanelView() {
        return this.Q;
    }

    @Override
    public int getOwnEmojiSearchPadding() {
        if (this.Q != null && this.t1) {
            return bm.M(120.0f);
        }
        return 0;
    }

    @Override
    public int getSheetTopMoveDelta() {
        return -bm.M(3.0f);
    }

    @Override
    public ArrayList<nxb> getThemeDescriptions() {
        ArrayList<nxb> arrayList = new ArrayList<>();
        int i = nwb.A5;
        dxb dxbVar = this.L;
        arrayList.add(new nxb(dxbVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(dxbVar, 16, new Class[]{q82.class}, (Paint) null, (Drawable[]) null, (mxb) null, nwb.a7));
        int i2 = nwb.p7;
        arrayList.add(new nxb(dxbVar, 262144, new Class[]{zk5.class}, new String[]{"textView2"}, (Drawable[]) null, (mxb) null, i2));
        int i3 = nwb.m6;
        arrayList.add(new nxb(dxbVar, 8388608, new Class[]{aq8.class}, new String[]{"deleteImageView"}, (Drawable[]) null, (mxb) null, i3));
        arrayList.add(new nxb(dxbVar, 8388608, new Class[]{aq8.class}, new String[]{"moveImageView"}, (Drawable[]) null, (mxb) null, i3));
        arrayList.add(new nxb(dxbVar, 262144, new Class[]{aq8.class}, new String[]{"textView2"}, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(dxbVar, 0, new Class[]{aq8.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i3));
        int i4 = nwb.k7;
        arrayList.add(new nxb(dxbVar, 0, new Class[]{aq8.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i4));
        arrayList.add(new nxb(dxbVar, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, nwb.M6));
        int i5 = nwb.N6;
        arrayList.add(new nxb(dxbVar, 0, new Class[]{ktb.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i5));
        arrayList.add(new nxb(dxbVar, 32, new Class[]{gtb.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, i5));
        arrayList.add(new nxb(dxbVar, 0, new Class[]{gtb.class}, new String[]{"imageView"}, (Drawable[]) null, (mxb) null, i4));
        return arrayList;
    }

    public final void h0() {
        int i;
        int i2;
        int i3;
        boolean z;
        boolean z2;
        boolean z3 = this.o0;
        CharSequence[] charSequenceArr = this.W;
        boolean z4 = false;
        if (z3) {
            int i4 = 0;
            i = 0;
            while (true) {
                boolean[] zArr = this.a0;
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
        if (this.J) {
            i2 = getMessagesController().n4.S2.f();
            i3 = getMessagesController().n4.T2.f();
        } else {
            i2 = 255;
            i3 = 100;
        }
        if ((TextUtils.isEmpty(m0(this.d0)) || this.d0.length() <= this.e1) && ((TextUtils.isEmpty(m0(this.e0)) || this.e0.length() <= 200) && !TextUtils.isEmpty(m0(this.c0)) && this.c0.length() <= i2)) {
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
        if (i6 < 1 || (this.o0 && i < 1)) {
            z = false;
        }
        if (TextUtils.isEmpty(this.e0) && TextUtils.isEmpty(this.c0) && TextUtils.isEmpty(this.d0) && !z5 && this.z1.a.size() <= 0) {
            this.t0 = true;
            z2 = true;
        } else {
            this.t0 = false;
            z2 = false;
        }
        f32 f32Var = this.d;
        if (z2 && !f32Var.G && !this.m1) {
            z4 = true;
        }
        f32Var.J = z4;
        this.j1 = z;
        f32Var.F(true);
    }

    public final void i0(gtb gtbVar, boolean z) {
        if (this.k0 != 0) {
            gtbVar.q(kh6.M0(2131746796, null), kh6.Q(this.k0), z, false);
        } else if (this.j0 != 0) {
            gtbVar.q(kh6.M0(2131746798, null), kh6.G(this.j0 / 3600, "Hours", new Object[0]), z, false);
        } else {
            gtbVar.q(kh6.M0(2131746796, null), null, z, false);
        }
    }

    public final void j0(fp8 fp8Var, boolean z) {
        boolean z2;
        TLRPC.Photo photo;
        String str = fp8Var.b;
        f7d f7dVar = this.f0;
        boolean containsKey = f7dVar.c.containsKey(str);
        TLRPC.WebPage webPage = (TLRPC.WebPage) f7dVar.b.get(fp8Var.b);
        nn0 nn0Var = fp8Var.s;
        ImageReceiver imageReceiver = fp8Var.a;
        if (!containsKey && !(webPage instanceof TLRPC.TL_webPagePending)) {
            z2 = false;
        } else {
            z2 = true;
        }
        fp8Var.r.a(z2, z);
        fp8Var.n = webPage;
        if (webPage != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize x = hf4.x(photo.sizes, 40, false, null, false);
            imageReceiver.Z(ws5.f(hf4.x(webPage.photo.sizes, bm.M(36.0f), false, x, true), webPage.photo), "48_48", ws5.f(x, webPage.photo), "48_48_b", null, 0L, null, webPage, 1);
            nn0Var.a(true, z);
            return;
        }
        nn0Var.a(false, z);
        imageReceiver.f();
    }

    public final void k0() {
        if (this.t1) {
            this.Q.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.Q.getLayoutParams();
            layoutParams.height -= bm.M(120.0f);
            this.Q.setLayoutParams(layoutParams);
            this.n1 = layoutParams.height;
            this.u1 = this.t1;
            this.t1 = false;
            d0(-bm.M(120.0f));
        }
    }

    public final void l0(android.view.View r11, defpackage.aq8 r12, boolean r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x82.l0(android.view.View, aq8, boolean):void");
    }

    @Override
    public final boolean m() {
        if (this.m1) {
            n0(true);
            return true;
        }
        return false;
    }

    @Override
    public final void n() {
        if (!this.S && !this.m1 && !this.r1 && !this.t1) {
            o0();
        }
    }

    public final void n0(boolean z) {
        if (this.U) {
            if (this.m1) {
                a54 a54Var = this.Q;
                a54Var.Q.G0();
                a54Var.J.scrollTo(0, 0);
                a54Var.E(1);
                a54Var.R.g1(0, 0);
                this.Q.r(false);
                if (z) {
                    this.Q.z();
                }
                this.t1 = false;
                x0(0);
            }
            if (z) {
                a54 a54Var2 = this.Q;
                if (a54Var2 != null && a54Var2.getVisibility() == 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.Q.getMeasuredHeight());
                    ofFloat.addUpdateListener(new d82(this, (byte) 0));
                    this.r1 = true;
                    ofFloat.addListener(new g82(this, (byte) 2));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(E1);
                    ofFloat.start();
                    return;
                }
                o0();
            }
        }
    }

    @Override
    public final boolean o() {
        return this.j1;
    }

    public final void o0() {
        a54 a54Var;
        s02 emojiButton;
        if (!this.m1 && (a54Var = this.Q) != null && a54Var.getVisibility() != 8) {
            aq8 aq8Var = this.s1;
            if (aq8Var != null && (emojiButton = aq8Var.getEmojiButton()) != null) {
                emojiButton.j(q02.e, false);
            }
            this.Q.setVisibility(8);
        }
        int i = this.n1;
        this.n1 = 0;
        if (i != 0) {
            f0();
        }
    }

    @Override
    public final boolean p() {
        a54 a54Var = this.Q;
        if (a54Var != null && a54Var.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final void p0(aq8 aq8Var, boolean z) {
        ig9 U;
        if (this.U && z) {
            if (this.s1 == aq8Var && this.m1 && this.t1) {
                k0();
                this.m1 = false;
            }
            aq8 aq8Var2 = this.s1;
            this.s1 = aq8Var;
            aq8Var.setEmojiButtonVisibility(true);
            s02 emojiButton = aq8Var.getEmojiButton();
            q02 q02Var = q02.e;
            emojiButton.j(q02Var, false);
            dxb dxbVar = this.L;
            View G = dxbVar.G(aq8Var);
            if (G == null) {
                U = null;
            } else {
                U = dxbVar.U(G);
            }
            p82 p82Var = this.O;
            if (p82Var != null) {
                p82Var.f();
                if (U != null) {
                    View view = U.a;
                    if ((view instanceof aq8) && p82Var.getDelegate() != view) {
                        p82Var.setDelegate((aq8) view);
                    }
                }
            }
            if (aq8Var2 != null && aq8Var2 != aq8Var) {
                if (this.m1) {
                    k0();
                    n0(false);
                    t0();
                }
                aq8Var2.setEmojiButtonVisibility(false);
                aq8Var2.getEmojiButton().j(q02Var, false);
            }
        }
    }

    @Override
    public final int q() {
        return 1;
    }

    public final void q0(aq8 aq8Var) {
        this.s1 = aq8Var;
        if (this.m1) {
            k0();
            t0();
            return;
        }
        x0(1);
    }

    @Override
    public final boolean r() {
        if (this.m1) {
            n0(true);
            return true;
        } else if (!g0()) {
            return true;
        } else {
            return false;
        }
    }

    public final void r0(int i) {
        int i2;
        this.y1 = i;
        e eVar = this.d.k1;
        this.z1.b(i);
        if (i != -2 && i != -3) {
            i2 = 41026;
        } else {
            i2 = 74;
        }
        this.w1 = u0(eVar, i2, new a82(this, i, (byte) 0), new wj1(this, (byte) 29));
    }

    @Override
    public final void requestLayout() {
        if (this.u0) {
            return;
        }
        super.requestLayout();
    }

    public final void s0(int i) {
        f32 f32Var;
        e eVar;
        jp8 jp8Var = this.z1;
        if (jp8Var.b(i) != null) {
            ap8 b = jp8Var.b(i);
            if (b != null && (f32Var = this.d) != null && (eVar = f32Var.k1) != null) {
                Activity parentActivity = eVar.getParentActivity();
                if (b instanceof ep8) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(((ep8) b).b);
                    PhotoViewer.r0().T1(parentActivity, null, null);
                    PhotoViewer.r0().o1(arrayList, 0, 14, false, new h82(this, i), null);
                    return;
                }
                int i2 = 0;
                if (b instanceof kp8) {
                    kp8 kp8Var = (kp8) b;
                    yy2.e().m(parentActivity);
                    yy2.e().l(new qd(this, i, (byte) 4));
                    yy2 e = yy2.e();
                    TLRPC.Document document = kp8Var.b;
                    if (pa7.I2(document)) {
                        i2 = 2;
                    }
                    e.j(document, null, "", null, null, i2, false, kp8Var.c, this.c, 200);
                    return;
                } else if (b instanceof dp8) {
                    dp8 dp8Var = (dp8) b;
                    String str = dp8Var.d;
                    z0(i, new rp1(str, bm.j0(dp8Var.e, true, true) + " " + dp8Var.f, (byte) 1), bm.M(240.0f), bm.M(60.0f));
                    return;
                } else if (b instanceof ip8) {
                    ip8 ip8Var = (ip8) b;
                    TLRPC.Document F0 = ip8Var.b.F0();
                    String y1 = pa7.y1(F0);
                    z0(i, new r(y1, pa7.w1(F0) + " - " + kh6.R((int) pa7.H0(F0)), ip8Var, (byte) 1), bm.M(240.0f), bm.M(60.0f));
                    return;
                } else if (b instanceof hp8) {
                    z0(i, new h32((hp8) b, (byte) 1), bm.M(300.0f), (bm.M(300.0f) * 9) / 16);
                    return;
                } else if (b instanceof fp8) {
                    fp8 fp8Var = (fp8) b;
                    dk.d0(getContext(), this.c, fp8Var.b, fp8Var.n, new a82(this, i, (byte) 1), new b82(this, i, (byte) 0));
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

    public void setDelegate(w82 w82Var) {
        this.v0 = w82Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.d.invalidate();
    }

    public final void t0() {
        int i;
        aq8 aq8Var = this.s1;
        f32 f32Var = this.d;
        if (aq8Var != null) {
            this.R = true;
            EditTextBoldCursor editField = aq8Var.getEditField();
            editField.requestFocus();
            f32Var.w(editField);
        }
        if (bm.D) {
            i = 0;
        } else {
            i = 2;
        }
        x0(i);
        if (!bm.D && !this.q1 && !bm.E && !f32Var.m()) {
            this.S = true;
            p1 p1Var = this.g1;
            bm.r(p1Var);
            bm.g3(p1Var, 100L);
        }
    }

    @Override
    public final void updateColors() {
        try {
            this.v1.setColor(nwb.w0(nwb.Wl, this.c));
            A0();
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    public final void v0(int i, ap8 ap8Var) {
        int i2;
        jp8 jp8Var = this.z1;
        if (ap8Var != null) {
            jp8Var.a.put(i, ap8Var);
        } else {
            jp8Var.a.remove(i);
        }
        if (i == -2) {
            i2 = this.z0;
        } else if (i == -3) {
            i2 = this.B0;
        } else {
            int i3 = this.F0;
            if (i3 >= 0 && i >= 0 && i < this.b0) {
                i2 = i + i3;
            } else {
                i2 = -1;
            }
        }
        if (i2 >= 0) {
            ig9 L = this.L.L(i2);
            if (L != null) {
                View view = L.a;
                if (view instanceof aq8) {
                    ((aq8) view).e.a(ap8Var, true);
                }
            }
            this.K.g(i2);
        }
        if (ap8Var instanceof fp8) {
            fp8 fp8Var = (fp8) ap8Var;
            String str = fp8Var.b;
            pg2 pg2Var = new pg2(this, ap8Var, (byte) 10);
            f7d f7dVar = this.f0;
            HashMap hashMap = f7dVar.c;
            HashMap hashMap2 = f7dVar.b;
            if (hashMap2.containsKey(str)) {
                pg2Var.a((TLRPC.WebPage) hashMap2.get(str), null);
            } else {
                boolean containsKey = hashMap.containsKey(str);
                ArrayList arrayList = (ArrayList) hashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashMap.put(str, arrayList);
                }
                arrayList.add(pg2Var);
                if (!containsKey) {
                    TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                    getwebpagepreview.message = str;
                    ConnectionsManager.getInstance(f7dVar.a).sendRequestTyped(getwebpagepreview, new tc((byte) 0), new lg7(f7dVar, str, (byte) 21));
                }
            }
            j0(fp8Var, false);
        }
        h0();
    }

    @Override
    public final void w() {
        this.T = true;
        f32 f32Var = this.d;
        f32Var.y2.r.remove(this);
        dv7.f(f32Var.N2).n(this, dv7.y0);
        if (this.U) {
            dv7.e().n(this, dv7.n4);
            a54 a54Var = this.Q;
            if (a54Var != null) {
                f32Var.y2.removeView(a54Var);
            }
        }
    }

    public final void w0(int r5, android.view.View r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x82.w0(int, android.view.View):void");
    }

    public final void x0(int i) {
        boolean z;
        int i2;
        aq8 aq8Var;
        if (this.U) {
            s02 s02Var = null;
            f32 f32Var = this.d;
            if (i == 1) {
                a54 a54Var = this.Q;
                if (a54Var != null && a54Var.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                a54 a54Var2 = this.Q;
                if (a54Var2 != null && a54Var2.d1 != njc.t0) {
                    f32Var.y2.removeView(a54Var2);
                    this.Q = null;
                    a54Var2 = null;
                }
                if (a54Var2 == null) {
                    a54 a54Var3 = new a54(null, true, false, false, getContext(), true, null, null, true, this.c, false, false);
                    this.Q = a54Var3;
                    a54Var3.c = 3;
                    a54Var3.x0 = false;
                    a54Var3.x2 = false;
                    a54Var3.setShouldDrawBackground(false);
                    a54 a54Var4 = this.Q;
                    a54Var4.V0 = false;
                    a54Var4.setVisibility(8);
                    if (f32Var.m()) {
                        this.Q.setForseMultiwindowLayout(true);
                    }
                    this.Q.setDelegate(new f82(this));
                    f32Var.y2.addView(this.Q);
                    this.Q.setBottomInset(f32Var.T.e);
                }
                this.Q.setVisibility(0);
                this.m1 = true;
                a54 a54Var5 = this.Q;
                if (this.o1 <= 0) {
                    if (f32Var.m()) {
                        this.o1 = bm.M(150.0f);
                    } else {
                        this.o1 = xi7.d1().getInt("kbd_height", bm.M(200.0f));
                    }
                }
                if (this.p1 <= 0) {
                    if (f32Var.m()) {
                        this.p1 = bm.M(150.0f);
                    } else {
                        this.p1 = xi7.d1().getInt("kbd_height_land3", bm.M(200.0f));
                    }
                }
                if (f32Var.o()) {
                    i2 = this.p1;
                } else {
                    i2 = this.o1;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) a54Var5.getLayoutParams();
                layoutParams.height = f32Var.T.e + i2;
                a54Var5.setLayoutParams(layoutParams);
                if (!bm.E && !f32Var.m() && (aq8Var = this.s1) != null) {
                    f32Var.j(aq8Var.getEditField());
                }
                this.n1 = i2;
                f0();
                f32Var.y2.requestLayout();
                aq8 aq8Var2 = this.s1;
                if (aq8Var2 != null) {
                    s02Var = aq8Var2.getEmojiButton();
                }
                if (s02Var != null) {
                    s02Var.j(q02.d, true);
                }
                if (!z && !this.q1) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.n1, 0.0f);
                    ofFloat.addUpdateListener(new d82(this, (byte) 1));
                    ofFloat.addListener(new g82(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(E1);
                    ofFloat.start();
                    return;
                }
                return;
            }
            aq8 aq8Var3 = this.s1;
            if (aq8Var3 != null) {
                s02Var = aq8Var3.getEmojiButton();
            }
            if (s02Var != null) {
                s02Var.j(q02.e, true);
            }
            a54 a54Var6 = this.Q;
            if (a54Var6 != null) {
                this.m1 = false;
                this.t1 = false;
                if (bm.D || bm.E) {
                    a54Var6.setVisibility(8);
                }
            }
            if (i == 0) {
                this.n1 = 0;
            }
            f0();
            f32Var.y2.requestLayout();
        }
    }

    public final void y0(int i) {
        ig9 L = this.L.L(this.F0 + i);
        if (L != null) {
            View view = L.a;
            if (view instanceof aq8) {
                aq8 aq8Var = (aq8) view;
                if (aq8Var.getTop() > bm.M(40.0f)) {
                    p82 p82Var = this.O;
                    if (p82Var != null) {
                        p82Var.f();
                    }
                    String M0 = kh6.M0(2131746848, null);
                    zl5 zl5Var = this.P;
                    zl5Var.setText(M0);
                    zl5Var.c(aq8Var.getCheckBox());
                    ImageView imageView = zl5Var.b;
                    imageView.setTranslationX(imageView.getTranslationX() + bm.M(48.0f));
                    zl5Var.setTranslationY(zl5Var.getTranslationY() + bm.M(10.0f));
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

    public final void z0(int i, hlc hlcVar, int i2, int i3) {
        wz5 I = wz5.I(this, null, new View(getContext()));
        I.s = (short) 0;
        I.t = false;
        I.b(2131232341, kh6.M0(2131745935, null), new b82(this, i, (byte) 1), false);
        I.b(2131232118, kh6.M0(2131751556, null), new b82(this, i, (byte) 2), true);
        j2a j2aVar = new j2a(getContext(), this.c);
        I.p = new pn1(j2aVar, (byte) 1);
        I.j0 = bm.M(185.0f);
        I.b0();
        j2aVar.e(I);
        qm0 c = j2aVar.n.c(null, null, false);
        c.q(v2e.k(j2aVar.b));
        c.r(bm.M(8.0f));
        c.T.e = true;
        c.s(bm.M(16.0f));
        j2aVar.G = c;
        j2aVar.F = (Drawable) hlcVar.a(j2aVar.s);
        Point point = bm.q;
        int i4 = (point.x - i2) / 2;
        int i5 = (point.y - i3) / 2;
        int i6 = i2 + i4;
        int i7 = i3 + i5;
        c.setBounds(i4 - bm.M(8.0f), i5 - bm.M(8.0f), bm.M(8.0f) + i6, bm.M(8.0f) + i7);
        j2aVar.F.setBounds(i4, i5, i6, i7);
        ((FrameLayout.LayoutParams) j2aVar.y.getLayoutParams()).gravity = 1;
        j2aVar.M = true;
        j2aVar.show();
    }
}
