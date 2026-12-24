package defpackage;

import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tlgen.TLMethod_chatlists_exportChatlistInvite;
import org.telegram.tlgen.TLMethod_chatlists_getExportedInvites;
import org.telegram.ui.ActionBar.e;
public final class yi4 extends sz0 {
    public int O1;
    public final vj7 P1;
    public final ArrayList Q1;
    public final FrameLayout R1;
    public xi4 S1;
    public final TextView T1;
    public final ArrayList U1;
    public final ArrayList V1;

    public yi4(e eVar, vj7 vj7Var, ArrayList arrayList) {
        super(eVar, false);
        ArrayList arrayList2 = new ArrayList();
        this.Q1 = arrayList2;
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.P1 = vj7Var;
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        Y0(false);
        this.k1.setTitle(V0(null));
        G(p0c.v0(null, p0c.b5, false));
        this.O1 = this.F0;
        TextView textView = new TextView(getContext());
        this.T1 = textView;
        textView.setTextSize(1, 14.0f);
        r1c.X(textView, p0c.Bi, null);
        textView.setTypeface(bm.o());
        textView.setBackground(g0c.f(p0c.xi, 8.0f));
        textView.setText(wi6.M0(2131750597, null));
        textView.setGravity(17);
        textView.setOnClickListener(new th3(this, (byte) 12));
        FrameLayout.LayoutParams d = o6f.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f);
        int i = d.leftMargin;
        int i2 = this.s0;
        d.leftMargin = i + i2;
        d.rightMargin += i2;
        this.b.addView(textView, d);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.R1 = frameLayout;
        this.b.addView(frameLayout, o6f.d(-1, 100.0f, 80, 6.0f, 0.0f, 6.0f, 0.0f));
        X0();
    }

    public static void W0(e eVar, vj7 vj7Var, nz3 nz3Var) {
        long currentTimeMillis = System.currentTimeMillis();
        TLMethod_chatlists_getExportedInvites tLMethod_chatlists_getExportedInvites = new TLMethod_chatlists_getExportedInvites();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tLMethod_chatlists_getExportedInvites.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = vj7Var.a;
        eVar.getConnectionsManager().sendRequest(tLMethod_chatlists_getExportedInvites, new ku0(eVar, vj7Var, nz3Var, currentTimeMillis, (byte) 1));
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        xi4 xi4Var = new xi4(this);
        this.S1 = xi4Var;
        return xi4Var;
    }

    @Override
    public final CharSequence F0() {
        return V0(null);
    }

    @Override
    public final void L0(oya oyaVar) {
        bi9 bi9Var = this.j1;
        bi9Var.setOverScrollMode(2);
        bi9Var.setOnItemClickListener(new u(this, (byte) 28));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(a73.h);
        qe3Var.n(350L);
        bi9Var.setItemAnimator(qe3Var);
    }

    public final void U0() {
        vj7 vj7Var;
        e eVar;
        ArrayList<TLRPC.InputPeer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            vj7Var = this.P1;
            int size = vj7Var.h.size();
            eVar = this.n1;
            if (i >= size) {
                break;
            }
            long longValue = ((Long) vj7Var.h.get(i)).longValue();
            if (longValue < 0 && kj4.j0(eVar.getMessagesController().M0(Long.valueOf(-longValue)))) {
                arrayList.add(eVar.getMessagesController().l1(longValue));
            }
            i++;
        }
        if (arrayList.isEmpty()) {
            dismiss();
            eVar.presentFragment(new hi4(vj7Var, null));
            return;
        }
        TLMethod_chatlists_exportChatlistInvite tLMethod_chatlists_exportChatlistInvite = new TLMethod_chatlists_exportChatlistInvite();
        TL_chatlists.TL_inputChatlistDialogFilter tL_inputChatlistDialogFilter = new TL_chatlists.TL_inputChatlistDialogFilter();
        tLMethod_chatlists_exportChatlistInvite.chatlist = tL_inputChatlistDialogFilter;
        tL_inputChatlistDialogFilter.filter_id = vj7Var.a;
        tLMethod_chatlists_exportChatlistInvite.peers = arrayList;
        tLMethod_chatlists_exportChatlistInvite.title = "";
        eVar.getConnectionsManager().sendRequest(tLMethod_chatlists_exportChatlistInvite, new tf(this, (byte) 26));
    }

    public final CharSequence V0(j1b j1bVar) {
        Object obj;
        Paint.FontMetricsInt fontMetricsInt;
        vj7 vj7Var = this.P1;
        if (vj7Var != null) {
            if (j1bVar == null) {
                fontMetricsInt = null;
            } else {
                fontMetricsInt = j1bVar.getPaint().getFontMetricsInt();
            }
            obj = fc7.M5(sy3.m(new SpannableStringBuilder(vj7Var.b), fontMetricsInt, false, null, 0), vj7Var.c, fontMetricsInt, false);
        } else {
            obj = "";
        }
        return wi6.V(null, null, 2131750594, obj);
    }

    public final void X0() {
        int i;
        int i2;
        ArrayList arrayList = this.Q1;
        if (arrayList.isEmpty()) {
            i = 0;
        } else {
            i = 8;
        }
        this.T1.setVisibility(i);
        int M = bm.M(6.0f);
        int M2 = bm.M(6.0f);
        if (arrayList.isEmpty()) {
            i2 = bm.M(68.0f);
        } else {
            i2 = 0;
        }
        this.j1.setPadding(M, 0, M2, i2);
    }

    public final void Y0(boolean z) {
        ArrayList arrayList = this.U1;
        arrayList.clear();
        ArrayList arrayList2 = this.V1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        ?? naVar = new na(0, false);
        naVar.d = null;
        arrayList2.add(naVar);
        ArrayList arrayList3 = this.Q1;
        if (!arrayList3.isEmpty()) {
            arrayList2.add(cj4.d(null));
            arrayList2.add(new na(8, false));
            for (int i = 0; i < arrayList3.size(); i++) {
                ?? naVar2 = new na(7, false);
                naVar2.m = (TL_chatlists.TL_exportedChatlistInvite) arrayList3.get(i);
                arrayList2.add(naVar2);
            }
        }
        xi4 xi4Var = this.S1;
        if (xi4Var != null) {
            if (z) {
                xi4Var.E(arrayList, arrayList2);
            } else {
                this.j1.getAdapter().f();
            }
        }
    }

    @Override
    public final void l0() {
        int v0;
        super.l0();
        try {
            if (this.F0 == this.O1 && (v0 = p0c.v0(null, p0c.b5, false)) != this.F0) {
                G(v0);
                this.O1 = this.F0;
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
