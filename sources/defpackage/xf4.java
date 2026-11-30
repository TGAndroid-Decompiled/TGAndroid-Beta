package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class xf4 extends oy0 {
    public int S1;
    public final id7 T1;
    public final ArrayList U1;
    public final FrameLayout V1;
    public wf4 W1;
    public final TextView X1;
    public final ArrayList Y1;
    public final ArrayList Z1;

    public xf4(e eVar, id7 id7Var, ArrayList arrayList) {
        super(eVar, false);
        ArrayList arrayList2 = new ArrayList();
        this.U1 = arrayList2;
        this.Y1 = new ArrayList();
        this.Z1 = new ArrayList();
        this.T1 = id7Var;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        d1(false);
        this.o1.setTitle(a1(null));
        K(pqb.w0(null, pqb.h5, false));
        this.S1 = this.H0;
        TextView textView = new TextView(getContext());
        this.X1 = textView;
        textView.setTextSize(1, 14.0f);
        nrb.X(textView, pqb.Ji, null);
        textView.setTypeface(gl.o());
        textView.setBackground(gqb.f(pqb.Fi, 8.0f));
        textView.setText(sc6.M0(2131750598, null));
        textView.setGravity(17);
        textView.setOnClickListener(new vh3(this, (byte) 11));
        FrameLayout.LayoutParams d = que.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f);
        int i = d.leftMargin;
        int i2 = this.u0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(textView, d);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.V1 = frameLayout;
        this.b.addView(frameLayout, que.d(-1, 100.0f, 80, 6.0f, 0.0f, 6.0f, 0.0f));
        c1();
    }

    public static void b1(e eVar, id7 id7Var, uw3 uw3Var) {
        long currentTimeMillis = System.currentTimeMillis();
        TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = id7Var.a;
        eVar.getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new ft0(eVar, id7Var, uw3Var, currentTimeMillis, (byte) 1));
    }

    @Override
    public final k99 H0(l99 l99Var) {
        wf4 wf4Var = new wf4(this);
        this.W1 = wf4Var;
        return wf4Var;
    }

    @Override
    public final CharSequence K0() {
        return a1(null);
    }

    @Override
    public final void Q0(jpa jpaVar) {
        l99 l99Var = this.n1;
        l99Var.setOverScrollMode(2);
        l99Var.setOnItemClickListener(new u(this, (byte) 28));
        ic3 ic3Var = new ic3();
        ic3Var.m = false;
        ic3Var.C = false;
        ic3Var.o(t43.h);
        ic3Var.n(350L);
        l99Var.setItemAnimator(ic3Var);
    }

    public final void Z0() {
        id7 id7Var;
        e eVar;
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            id7Var = this.T1;
            int size = id7Var.h.size();
            eVar = this.r1;
            if (i >= size) {
                break;
            }
            long longValue = ((Long) id7Var.h.get(i)).longValue();
            if (longValue < 0 && kg4.h0(eVar.getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(eVar.getMessagesController().j1(longValue));
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            dismiss();
            eVar.presentFragment(new gf4(id7Var, null));
            return;
        }
        TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = id7Var.a;
        tL_chatlists_exportChatlistInvite.peers = arrayList;
        tL_chatlists_exportChatlistInvite.title = "";
        eVar.getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new xe(this, (byte) 27));
    }

    public final CharSequence a1(fsa fsaVar) {
        Object obj;
        Paint.FontMetricsInt fontMetricsInt;
        id7 id7Var = this.T1;
        if (id7Var != null) {
            if (fsaVar == null) {
                fontMetricsInt = null;
            } else {
                fontMetricsInt = fsaVar.getPaint().getFontMetricsInt();
            }
            obj = y57.A5(yv3.m(new SpannableStringBuilder(id7Var.b), fontMetricsInt, false, null, 0), id7Var.c, fontMetricsInt, false);
        } else {
            obj = "";
        }
        return sc6.V(null, null, 2131750595, obj);
    }

    public final void c1() {
        int i;
        int i2;
        ArrayList arrayList = this.U1;
        if (arrayList.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        this.X1.setVisibility(i);
        int M = gl.M(6.0f);
        int M2 = gl.M(6.0f);
        if (arrayList.isEmpty()) {
            i2 = gl.M(68.0f);
        } else {
            i2 = 0;
        }
        this.n1.setPadding(M, 0, M2, i2);
    }

    public final void d1(boolean z) {
        ArrayList arrayList = this.Y1;
        arrayList.clear();
        ArrayList arrayList2 = this.Z1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        ?? jaVar = new ja(0, false);
        jaVar.d = null;
        arrayList2.add(jaVar);
        ArrayList arrayList3 = this.U1;
        if (!arrayList3.isEmpty()) {
            arrayList2.add(bg4.d(null));
            arrayList2.add(new ja(8, false));
            for (int i = 0; i < arrayList3.size(); i++) {
                ?? jaVar2 = new ja(7, false);
                jaVar2.m = (TL_chatlists.TL_exportedChatlistInvite) arrayList3.get(i);
                arrayList2.add(jaVar2);
            }
        }
        wf4 wf4Var = this.W1;
        if (wf4Var != null) {
            if (z) {
                wf4Var.E(arrayList, arrayList2);
            } else {
                this.n1.getAdapter().f();
            }
        }
    }

    @Override
    public final void p0() {
        int w0;
        super.p0();
        try {
            if (this.H0 == this.S1 && (w0 = pqb.w0(null, pqb.h5, false)) != this.H0) {
                K(w0);
                this.S1 = this.H0;
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
