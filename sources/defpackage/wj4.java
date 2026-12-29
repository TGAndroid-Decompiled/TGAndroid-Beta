package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class wj4 extends d01 {
    public int R1;
    public final sj7 S1;
    public final ArrayList T1;
    public final FrameLayout U1;
    public vj4 V1;
    public final TextView W1;
    public final ArrayList X1;
    public final ArrayList Y1;

    public wj4(e eVar, sj7 sj7Var, ArrayList arrayList) {
        super(eVar, false);
        ArrayList arrayList2 = new ArrayList();
        this.T1 = arrayList2;
        this.X1 = new ArrayList();
        this.Y1 = new ArrayList();
        this.S1 = sj7Var;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        Y0(false);
        this.n1.setTitle(V0(null));
        E(yle.v0(null, yle.b5, false));
        this.R1 = this.I0;
        TextView textView = new TextView(getContext());
        this.W1 = textView;
        textView.setTextSize(1, 14.0f);
        ane.X(textView, yle.Bi, null);
        textView.setTypeface(nm.o());
        textView.setBackground(qle.f(yle.xi, 8.0f));
        textView.setText(fj6.M0(2131750564, null));
        textView.setGravity(17);
        textView.setOnClickListener(new uh3(this, (byte) 13));
        FrameLayout.LayoutParams d = euh.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f);
        int i = d.leftMargin;
        int i2 = this.v0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(textView, d);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.U1 = frameLayout;
        this.b.addView(frameLayout, euh.d(-1, 100.0f, 80, 6.0f, 0.0f, 6.0f, 0.0f));
        X0();
    }

    public static void W0(e eVar, sj7 sj7Var, al4 al4Var) {
        long currentTimeMillis = System.currentTimeMillis();
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLMethod.chatlist = tLObject;
        tLObject.filter_id = sj7Var.a;
        eVar.getConnectionsManager().sendRequest(tLMethod, new wu0(eVar, sj7Var, al4Var, currentTimeMillis, (byte) 1));
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        vj4 vj4Var = new vj4(this);
        this.V1 = vj4Var;
        return vj4Var;
    }

    @Override
    public final CharSequence F0() {
        return V0(null);
    }

    @Override
    public final void L0(uwa uwaVar) {
        ch9 ch9Var = this.m1;
        ch9Var.setOverScrollMode(2);
        ch9Var.setOnItemClickListener(new t(this, (byte) 29));
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        ch9Var.setItemAnimator(re3Var);
    }

    public final void U0() {
        sj7 sj7Var;
        e eVar;
        ArrayList<g8c> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            sj7Var = this.S1;
            int size = sj7Var.h.size();
            eVar = this.q1;
            if (i >= size) {
                break;
            }
            long longValue = ((Long) sj7Var.h.get(i)).longValue();
            if (longValue < 0 && ik4.r0(eVar.getMessagesController().O0(Long.valueOf(-longValue)))) {
                arrayList.add(eVar.getMessagesController().n1(longValue));
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            dismiss();
            eVar.presentFragment(new fj4(sj7Var, null));
            return;
        }
        dvd dvdVar = new dvd();
        ?? tLObject = new TLObject();
        dvdVar.chatlist = tLObject;
        tLObject.filter_id = sj7Var.a;
        dvdVar.peers = arrayList;
        dvdVar.title = "";
        eVar.getConnectionsManager().sendRequest(dvdVar, new fg(this, (byte) 25));
    }

    public final CharSequence V0(qza qzaVar) {
        Object obj;
        Paint.FontMetricsInt fontMetricsInt;
        sj7 sj7Var = this.S1;
        if (sj7Var != null) {
            if (qzaVar == null) {
                fontMetricsInt = null;
            } else {
                fontMetricsInt = qzaVar.getPaint().getFontMetricsInt();
            }
            obj = dc7.Q5(oz3.m(new SpannableStringBuilder(sj7Var.b), fontMetricsInt, false, null, 0), sj7Var.c, fontMetricsInt, false);
        } else {
            obj = "";
        }
        return fj6.V(null, null, 2131750561, obj);
    }

    public final void X0() {
        int i;
        int i2;
        ArrayList arrayList = this.T1;
        if (arrayList.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        this.W1.setVisibility(i);
        int M = nm.M(6.0f);
        int M2 = nm.M(6.0f);
        if (arrayList.isEmpty()) {
            i2 = nm.M(68.0f);
        } else {
            i2 = 0;
        }
        this.m1.setPadding(M, 0, M2, i2);
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.X1;
        arrayList.clear();
        ArrayList arrayList2 = this.Y1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        ?? laVar = new la(0, false);
        laVar.d = null;
        arrayList2.add(laVar);
        ArrayList arrayList3 = this.T1;
        if (!arrayList3.isEmpty()) {
            arrayList2.add(ak4.d(null));
            arrayList2.add(new la(8, false));
            for (int i = 0; i < arrayList3.size(); i++) {
                ?? laVar2 = new la(7, false);
                laVar2.m = (TL_chatlists.TL_exportedChatlistInvite) arrayList3.get(i);
                arrayList2.add(laVar2);
            }
        }
        vj4 vj4Var = this.V1;
        if (vj4Var != null) {
            if (z) {
                vj4Var.E(arrayList, arrayList2);
            } else {
                this.m1.getAdapter().f();
            }
        }
    }

    @Override
    public final void m0() {
        int v0;
        super.m0();
        try {
            if (this.I0 == this.R1 && (v0 = yle.v0(null, yle.b5, false)) != this.I0) {
                E(v0);
                this.R1 = this.I0;
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
