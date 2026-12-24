package defpackage;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getPollVotes;
public final class wz8 extends i01 {
    public static final ro K1 = new ro("placeholderAlpha", (byte) 10);
    public LinearGradient A1;
    public Matrix B1;
    public float C1;
    public float D1;
    public boolean E1;
    public final RectF F1;
    public final TLRPC.TL_messageMediaPoll G1;
    public boolean H1;
    public int I1;
    public int J1;
    public final qz8 k1;
    public final sz8 l1;
    public final Drawable m1;
    public final View n1;
    public final p40 o1;
    public AnimatorSet p1;
    public final fi7 q1;
    public final TLRPC.Poll r1;
    public final TLRPC.InputPeer s1;
    public final HashSet t1;
    public final HashMap u1;
    public final ArrayList v1;
    public final bo w1;
    public int x1;
    public final ArrayList y1;
    public final Paint z1;

    public wz8(Context context, int i, fi7 fi7Var, h8c h8cVar) {
        super(1, h8cVar, context, true);
        TLRPC.Message message;
        eqc eqcVar;
        TLRPC.TL_textWithEntities tL_textWithEntities;
        int i2;
        this.t1 = new HashSet();
        this.u1 = new HashMap();
        this.v1 = new ArrayList();
        this.y1 = new ArrayList();
        this.z1 = new Paint(1);
        this.E1 = true;
        this.F1 = new RectF();
        this.a = i;
        this.w = true;
        E();
        this.q1 = fi7Var;
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) fi7Var.k.media;
        this.G1 = tL_messageMediaPoll;
        this.r1 = tL_messageMediaPoll.poll;
        this.s1 = pq7.v1(this.a).m1(fi7.E0(fi7Var.k));
        ArrayList arrayList = new ArrayList();
        int size = tL_messageMediaPoll.results.results.size();
        Integer[] numArr = new Integer[size];
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            }
            TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i3);
            if (pollAnswerVoters.voters != 0) {
                TLRPC.TL_messages_votesList tL_messages_votesList = new TLRPC.TL_messages_votesList();
                int i4 = pollAnswerVoters.voters;
                i4 = i4 > 15 ? 10 : i4;
                for (int i5 = 0; i5 < i4; i5++) {
                    tL_messages_votesList.votes.add(new TLRPC.TL_messagePeerVoteInputOption());
                }
                int i6 = pollAnswerVoters.voters;
                tL_messages_votesList.next_offset = i4 < i6 ? "empty" : null;
                tL_messages_votesList.count = i6;
                this.v1.add(new vz8(tL_messages_votesList, pollAnswerVoters.option));
                TLMethod_messages_getPollVotes tLMethod_messages_getPollVotes = new TLMethod_messages_getPollVotes();
                tLMethod_messages_getPollVotes.peer = this.s1;
                tLMethod_messages_getPollVotes.id = this.q1.i1();
                if (pollAnswerVoters.voters <= 15) {
                    i2 = 15;
                } else {
                    i2 = 10;
                }
                tLMethod_messages_getPollVotes.limit = i2;
                tLMethod_messages_getPollVotes.option = pollAnswerVoters.option;
                Integer valueOf = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_getPollVotes, new ax0(this, numArr, i3, arrayList, pollAnswerVoters, (byte) 10)));
                numArr[i3] = valueOf;
                this.y1.add(valueOf);
            }
            i3++;
        }
        B0();
        Collections.sort(this.v1, new pz8(this));
        D0();
        Drawable mutate = context.getResources().getDrawable(2131232760).mutate();
        this.m1 = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(l8c.v0(null, l8c.c5, false), PorterDuff.Mode.MULTIPLY));
        sp3 sp3Var = new sp3(this, context);
        this.b = sp3Var;
        sp3Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i7 = this.v0;
        viewGroup.setPadding(i7, 0, i7, 0);
        qz8 qz8Var = new qz8(this, context);
        this.k1 = qz8Var;
        qz8Var.setSections(false);
        th3 th3Var = new th3();
        th3Var.c = (short) 150;
        th3Var.e = (short) 350;
        th3Var.f = (short) 0;
        th3Var.g = (short) 0;
        th3Var.d = (short) 0;
        th3Var.C = false;
        th3Var.i = new OvershootInterpolator(1.1f);
        th3Var.o = m93.h;
        qz8Var.setItemAnimator(th3Var);
        qz8Var.setClipToPadding(false);
        getContext();
        qz8Var.setLayoutManager(new au((byte) 12, 1, false));
        qz8Var.setHorizontalScrollBarEnabled(false);
        qz8Var.setVerticalScrollBarEnabled(false);
        qz8Var.setSectionsType(2);
        this.b.addView(qz8Var, mgf.e(-1, -1, 51));
        sz8 sz8Var = new sz8(this, context);
        this.l1 = sz8Var;
        qz8Var.setAdapter(sz8Var);
        n9c.l(qz8Var, 21, l8c.u5, null);
        qz8Var.setOnItemClickListener(new k0(this, context, (byte) 18));
        qz8Var.setOnScrollListener(new lk7(this, (byte) 6));
        bo boVar = new bo(context);
        this.w1 = boVar;
        boVar.setTextSize(1, 18.0f);
        boVar.setTypeface(cn.o());
        boVar.setPadding(cn.M(21.0f), cn.M(5.0f), cn.M(14.0f), cn.M(21.0f));
        int i8 = l8c.d5;
        n9c.X(boVar, i8, null);
        boVar.setTag(-33024);
        boVar.setLayoutParams(new hp9(-1, -2));
        TLRPC.TL_textWithEntities tL_textWithEntities2 = this.r1.question;
        if (tL_textWithEntities2 != null) {
            fi7 fi7Var2 = this.q1;
            if (fi7Var2 != null && fi7Var2.M2 && (message = fi7Var2.k) != null && (eqcVar = message.translatedPoll) != null && (tL_textWithEntities = eqcVar.a) != null) {
                tL_textWithEntities2 = tL_textWithEntities;
            }
            j38.i(boVar);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
            x57.i(tL_textWithEntities2.entities, tL_textWithEntities2.text, spannableStringBuilder, -1);
            CharSequence m = u24.m(spannableStringBuilder, boVar.getPaint().getFontMetricsInt(), false, null, 0);
            fi7.O5(m, tL_textWithEntities2.entities, boVar.getPaint().getFontMetricsInt(), false);
            boVar.setText(m);
        }
        p40 p40Var = new p40((byte) 3, context, this);
        this.o1 = p40Var;
        n9c.h(l8c.b5, null, p40Var);
        p40Var.setBackButtonImage(2131231249);
        n9c.l(p40Var, 1, i8, null);
        n9c.l(p40Var, 3, l8c.C5, null);
        n9c.l(p40Var, 5, i8, null);
        n9c.l(p40Var, 6, l8c.yj, null);
        p40Var.setOccupyStatusBar(false);
        p40Var.setAlpha(0.0f);
        p40Var.setTitle(xo6.M0(2131746722, null));
        boolean z = this.r1.quiz;
        TLRPC.PollResults pollResults = tL_messageMediaPoll.results;
        if (z) {
            p40Var.setSubtitle(xo6.G(pollResults.total_voters, "Answer", new Object[0]));
        } else {
            p40Var.setSubtitle(xo6.G(pollResults.total_voters, "Vote", new Object[0]));
        }
        this.b.addView(p40Var, mgf.c(-2.0f, -1));
        p40Var.setActionBarMenuOnItemClick(new b56(this, (byte) 24));
        View view = new View(context);
        this.n1 = view;
        view.setAlpha(0.0f);
        n9c.h(l8c.P5, null, view);
        this.b.addView(view, mgf.c(1.0f, -1));
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final int A0(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.v1;
            if (i >= arrayList.size()) {
                break;
            }
            vz8 vz8Var = (vz8) arrayList.get(i);
            if (vz8Var != null) {
                i2 += vz8Var.a;
                if (Arrays.equals(vz8Var.d, bArr)) {
                    i3 += vz8Var.a;
                }
            }
            i++;
        }
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = this.G1;
        if (tL_messageMediaPoll.poll.multiple_choice) {
            i2 = tL_messageMediaPoll.results.total_voters;
        }
        if (i2 <= 0) {
            return 0;
        }
        return Math.round((i3 / i2) * 100.0f);
    }

    public final void B0() {
        HashMap hashMap = this.u1;
        hashMap.clear();
        TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) this.q1.k.media;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.v1;
        int size = arrayList2.size();
        int i = 100;
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            vz8 vz8Var = (vz8) arrayList2.get(i3);
            ?? obj = new Object();
            arrayList.add(obj);
            hashMap.put(vz8Var, obj);
            if (!tL_messageMediaPoll.results.results.isEmpty()) {
                int size2 = tL_messageMediaPoll.results.results.size();
                int i4 = 0;
                while (true) {
                    if (i4 < size2) {
                        TLRPC.PollAnswerVoters pollAnswerVoters = tL_messageMediaPoll.results.results.get(i4);
                        if (Arrays.equals(vz8Var.d, pollAnswerVoters.option)) {
                            float f = (pollAnswerVoters.voters / tL_messageMediaPoll.results.total_voters) * 100.0f;
                            int i5 = (int) f;
                            obj.a = f - i5;
                            if (i2 == 0) {
                                i2 = i5;
                            } else if (i5 != 0 && i2 != i5) {
                                z = true;
                            }
                            i -= i5;
                        } else {
                            i4++;
                        }
                    }
                }
            }
        }
        if (z && i != 0) {
            Collections.sort(arrayList, new wv7((byte) 9));
            int min = Math.min(i, arrayList.size());
            for (int i6 = 0; i6 < min; i6++) {
                ((tz8) arrayList.get(i6)).getClass();
            }
        }
    }

    public final void C0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz8.C0():void");
    }

    @Override
    public final void D() {
        ArrayList arrayList = this.y1;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ConnectionsManager.getInstance(this.a).cancelRequest(((Integer) arrayList.get(i)).intValue(), true);
        }
        super.D();
    }

    public final void D0() {
        Paint paint = this.z1;
        if (paint == null) {
            return;
        }
        int v0 = l8c.v0(null, l8c.b5, false);
        int v02 = l8c.v0(null, l8c.c5, false);
        int y0 = cn.y0(v02, v0);
        paint.setColor(v02);
        float M = cn.M(500.0f);
        this.D1 = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{v02, y0, v02}, new float[]{0.0f, 0.18f, 0.36f}, Shader.TileMode.REPEAT);
        this.A1 = linearGradient;
        paint.setShader(linearGradient);
        Matrix matrix = new Matrix();
        this.B1 = matrix;
        this.A1.setLocalMatrix(matrix);
    }

    @Override
    public final ArrayList O() {
        ArrayList arrayList = new ArrayList();
        m30 m30Var = new m30(this, (byte) 13);
        arrayList.add(new p9c(this.b, 0, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.rj));
        ViewGroup viewGroup = this.b;
        Drawable[] drawableArr = {this.m1};
        int i = l8c.b5;
        arrayList.add(new p9c(viewGroup, 0, (Class[]) null, (Paint) null, drawableArr, (o9c) null, i));
        arrayList.add(new p9c(this.o1, 256, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.d5));
        qz8 qz8Var = this.k1;
        arrayList.add(new p9c(qz8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, m30Var, i));
        arrayList.add(new p9c(qz8Var, 0, new Class[]{View.class}, (String[]) null, (Drawable[]) null, m30Var, l8c.c5));
        arrayList.add(new p9c(qz8Var, 0, new Class[]{c5c.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, l8c.k6));
        arrayList.add(new p9c(qz8Var, 0, new Class[]{c5c.class}, new String[]{"imageView"}, (Drawable[]) null, (o9c) null, l8c.H6));
        return arrayList;
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int v0 = l8c.v0(null, l8c.c5, false);
            int v02 = l8c.v0(null, l8c.b5, false);
            if (this.H1 && v0 == this.I1 && v02 == this.J1) {
                return;
            }
            this.H1 = true;
            this.I1 = v0;
            this.J1 = v02;
            Drawable drawable = this.m1;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
            D0();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void y(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.X6));
        hashSet.add(Integer.valueOf(l8c.Y6));
        hashSet.add(Integer.valueOf(l8c.Z6));
    }

    public final void z0(View view) {
        qz8 qz8Var;
        View childAt;
        String str;
        ArrayList<TLRPC.MessageEntity> arrayList;
        TLRPC.Message message;
        int i = -2;
        while (true) {
            qz8Var = this.k1;
            int i2 = 0;
            if (i >= qz8Var.getChildCount()) {
                break;
            }
            if (i == -2) {
                childAt = view;
            } else if (i == -1) {
                childAt = qz8Var.getPinnedHeader();
            } else {
                childAt = qz8Var.getChildAt(i);
            }
            if ((childAt instanceof uz8) && (childAt.getTag(2131296587) instanceof vz8)) {
                uz8 uz8Var = (uz8) childAt;
                vz8 vz8Var = (vz8) childAt.getTag(2131296587);
                TLRPC.Poll poll = this.r1;
                int size = poll.answers.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size) {
                        TLRPC.PollAnswer pollAnswer = poll.answers.get(i3);
                        if (Arrays.equals(pollAnswer.option, vz8Var.d) && ((tz8) this.u1.get(vz8Var)) != null) {
                            TLRPC.TL_textWithEntities tL_textWithEntities = pollAnswer.text;
                            fi7 fi7Var = this.q1;
                            if (fi7Var != null && fi7Var.M2 && (message = fi7Var.k) != null && message.translatedPoll != null) {
                                while (true) {
                                    if (i2 >= fi7Var.k.translatedPoll.b.size()) {
                                        break;
                                    }
                                    TLRPC.PollAnswer pollAnswer2 = (TLRPC.PollAnswer) fi7Var.k.translatedPoll.b.get(i2);
                                    if (Arrays.equals(pollAnswer2.option, pollAnswer.option)) {
                                        tL_textWithEntities = pollAnswer2.text;
                                        break;
                                    }
                                    i2++;
                                }
                            }
                            if (tL_textWithEntities == null) {
                                str = "";
                                arrayList = null;
                            } else {
                                str = tL_textWithEntities.text;
                                arrayList = tL_textWithEntities.entities;
                            }
                            uz8Var.a(str, arrayList, A0(vz8Var.d), vz8Var.a, vz8Var.a(), true);
                            uz8Var.setTag(2131296587, vz8Var);
                        } else {
                            i3++;
                        }
                    }
                }
            }
            i++;
        }
        View view2 = qz8Var.t1;
        if (view2 != null) {
            view2.measure(View.MeasureSpec.makeMeasureSpec(qz8Var.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(qz8Var.getMeasuredHeight(), 0));
            View view3 = qz8Var.t1;
            view3.layout(0, 0, view3.getMeasuredWidth(), qz8Var.t1.getMeasuredHeight());
            qz8Var.invalidate();
        }
        qz8Var.invalidate();
    }
}
