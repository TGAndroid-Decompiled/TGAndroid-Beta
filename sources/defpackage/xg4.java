package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
public final class xg4 extends zy0 {
    public int O1;
    public final lf7 P1;
    public final ArrayList Q1;
    public final FrameLayout R1;
    public wg4 S1;
    public final TextView T1;
    public final ArrayList U1;
    public final ArrayList V1;

    public xg4(e eVar, lf7 lf7Var, ArrayList arrayList) {
        super(eVar, false);
        ArrayList arrayList2 = new ArrayList();
        this.Q1 = arrayList2;
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.P1 = lf7Var;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        X0(false);
        this.k1.setTitle(U0(null));
        H(zsb.w0(null, zsb.h5, false));
        this.O1 = this.F0;
        TextView textView = new TextView(getContext());
        this.T1 = textView;
        textView.setTextSize(1, 14.0f);
        xtb.X(textView, zsb.Ji, null);
        textView.setTypeface(gl.o());
        textView.setBackground(rsb.f(zsb.Fi, 8.0f));
        textView.setText(ue6.M0(2131750598, null));
        textView.setGravity(17);
        textView.setOnClickListener(new ri3(this, (byte) 11));
        FrameLayout.LayoutParams d = rxe.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(textView, d);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.R1 = frameLayout;
        this.b.addView(frameLayout, rxe.d(-1, 100.0f, 80, 6.0f, 0.0f, 6.0f, 0.0f));
        W0();
    }

    public static void V0(e eVar, lf7 lf7Var, zw3 zw3Var) {
        long currentTimeMillis = System.currentTimeMillis();
        TL_chatlists.TL_chatlists_getExportedInvites tL_chatlists_getExportedInvites = new TL_chatlists.TL_chatlists_getExportedInvites();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = lf7Var.a;
        eVar.getConnectionsManager().sendRequest(tL_chatlists_getExportedInvites, new rt0(eVar, lf7Var, zw3Var, currentTimeMillis, (byte) 1));
    }

    @Override
    public final pb9 B0(qb9 qb9Var) {
        wg4 wg4Var = new wg4(this);
        this.S1 = wg4Var;
        return wg4Var;
    }

    @Override
    public final CharSequence E0() {
        return U0(null);
    }

    @Override
    public final void K0(sra sraVar) {
        qb9 qb9Var = this.j1;
        qb9Var.setOverScrollMode(2);
        qb9Var.setOnItemClickListener(new u(this, (byte) 28));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        qb9Var.setItemAnimator(fd3Var);
    }

    public final void T0() {
        lf7 lf7Var;
        e eVar;
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            lf7Var = this.P1;
            int size = lf7Var.h.size();
            eVar = this.n1;
            if (i >= size) {
                break;
            }
            long longValue = ((Long) lf7Var.h.get(i)).longValue();
            if (longValue < 0 && lh4.i0(eVar.getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(eVar.getMessagesController().j1(longValue));
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            dismiss();
            eVar.presentFragment(new hg4(lf7Var, null));
            return;
        }
        TL_chatlists.TL_chatlists_exportChatlistInvite tL_chatlists_exportChatlistInvite = new TL_chatlists.TL_chatlists_exportChatlistInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tL_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = lf7Var.a;
        tL_chatlists_exportChatlistInvite.peers = arrayList;
        tL_chatlists_exportChatlistInvite.title = "";
        eVar.getConnectionsManager().sendRequest(tL_chatlists_exportChatlistInvite, new xe(this, (byte) 27));
    }

    public final CharSequence U0(oua ouaVar) {
        Object obj;
        Paint.FontMetricsInt fontMetricsInt;
        lf7 lf7Var = this.P1;
        if (lf7Var != null) {
            if (ouaVar == null) {
                fontMetricsInt = null;
            } else {
                fontMetricsInt = ouaVar.getPaint().getFontMetricsInt();
            }
            obj = z77.A5(yw3.m(new SpannableStringBuilder(lf7Var.b), fontMetricsInt, false, null, 0), lf7Var.c, fontMetricsInt, false);
        } else {
            obj = "";
        }
        return ue6.V(null, null, 2131750595, obj);
    }

    public final void W0() {
        int i;
        int i2;
        ArrayList arrayList = this.Q1;
        if (arrayList.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        this.T1.setVisibility(i);
        int M = gl.M(6.0f);
        int M2 = gl.M(6.0f);
        if (arrayList.isEmpty()) {
            i2 = gl.M(68.0f);
        } else {
            i2 = 0;
        }
        this.j1.setPadding(M, 0, M2, i2);
    }

    public final void X0(boolean z) {
        ArrayList arrayList = this.U1;
        arrayList.clear();
        ArrayList arrayList2 = this.V1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        ?? jaVar = new ja(0, false);
        jaVar.d = null;
        arrayList2.add(jaVar);
        ArrayList arrayList3 = this.Q1;
        if (!arrayList3.isEmpty()) {
            arrayList2.add(bh4.d(null));
            arrayList2.add(new ja(8, false));
            for (int i = 0; i < arrayList3.size(); i++) {
                ?? jaVar2 = new ja(7, false);
                jaVar2.m = (TL_chatlists.TL_exportedChatlistInvite) arrayList3.get(i);
                arrayList2.add(jaVar2);
            }
        }
        wg4 wg4Var = this.S1;
        if (wg4Var != null) {
            if (z) {
                wg4Var.E(arrayList, arrayList2);
            } else {
                this.j1.getAdapter().f();
            }
        }
    }

    @Override
    public final void l0() {
        int w0;
        super.l0();
        try {
            if (this.F0 == this.O1 && (w0 = zsb.w0(null, zsb.h5, false)) != this.F0) {
                H(w0);
                this.O1 = this.F0;
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
