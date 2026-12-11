package defpackage;

import android.app.Activity;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.StickersActivity;
public final class xz1 implements z34 {
    public final ChatActivityEnterView a;

    public xz1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean A() {
        return this.a.o4;
    }

    public final void B(View view, Object obj, String str, Object obj2, boolean z, int i, int i2, vt6 vt6Var, boolean z2) {
        j02 j02Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        j02 j02Var2 = chatActivityEnterView.G0;
        hw1 hw1Var = chatActivityEnterView.E3;
        wv1 wv1Var = chatActivityEnterView.K3;
        if (wv1Var != null && hw1Var != null && wv1Var.f) {
            hw1Var.wc();
        } else if (c() && i == 0) {
            ck.I(chatActivityEnterView.D3, hw1Var.a(), new uz1(this, view, obj, str, obj2, vt6Var, z2), chatActivityEnterView.K4);
        } else if (chatActivityEnterView.H0 > 0 && !c()) {
            e02 e02Var = chatActivityEnterView.O3;
            if (e02Var != null) {
                if (view != null) {
                    j02Var = view;
                } else {
                    j02Var = j02Var2;
                }
                e02Var.e1(j02Var, ((kua) j02Var2.c).getText(), true);
            }
        } else {
            ck.X(chatActivityEnterView.R, chatActivityEnterView.F3, 1, new vx1(this, obj, vt6Var, z, i, i2, z2, str, obj2));
        }
    }

    @Override
    public final long a() {
        return this.a.F3;
    }

    @Override
    public final boolean b() {
        hw1 hw1Var = this.a.E3;
        if (hw1Var != null && hw1Var.N4()) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean c() {
        hw1 hw1Var = this.a.E3;
        if (hw1Var != null && hw1Var.X7()) {
            return true;
        }
        return false;
    }

    @Override
    public final void d(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        wz1 wz1Var = chatActivityEnterView.P3;
        if (wz1Var != null && !wz1Var.I) {
            wz1Var.j1.b(stickerSet, inputStickerSet);
            return;
        }
        e eVar = chatActivityEnterView.E3;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        e eVar2 = eVar;
        if (eVar2 != null && chatActivityEnterView.D3 != null) {
            if (stickerSet != null) {
                inputStickerSet = new TLRPC.TL_inputStickerSetID();
                inputStickerSet.access_hash = stickerSet.access_hash;
                inputStickerSet.id = stickerSet.id;
            }
            adb adbVar = new adb(chatActivityEnterView.D3, eVar2, inputStickerSet, null, chatActivityEnterView, chatActivityEnterView.K4);
            eVar2.showDialog(adbVar);
            if (z) {
                adbVar.C0();
            }
        }
    }

    @Override
    public final void e(Object obj, Object obj2) {
        File file;
        ChatActivityEnterView chatActivityEnterView = this.a;
        hw1 hw1Var = chatActivityEnterView.E3;
        if (hw1Var != null) {
            PhotoViewer.r0().T1(null, hw1Var, hw1Var.Ha);
            if (obj instanceof TLRPC.Document) {
                gf4.H(chatActivityEnterView.R);
                file = gf4.K((TLRPC.Document) obj);
            } else {
                file = null;
            }
            if (file != null) {
                File file2 = new File(gf4.A(4), file.getName());
                if (!file.exists()) {
                    if (file2.exists()) {
                        file = file2;
                    } else {
                        return;
                    }
                }
                ArrayList arrayList = new ArrayList();
                vt6 vt6Var = new vt6(0, file.getAbsolutePath(), 0, false, 0, 0);
                vt6Var.a = null;
                vt6Var.b = true;
                arrayList.add(vt6Var);
                PhotoViewer.r0().o1(arrayList, 0, 12, false, new vz1(this, obj, obj2, vt6Var), chatActivityEnterView.E3);
            }
        }
    }

    @Override
    public final int f() {
        int threadMessageId;
        threadMessageId = this.a.getThreadMessageId();
        return threadMessageId;
    }

    @Override
    public final void g(kec kecVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        e eVar = chatActivityEnterView.E3;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        e eVar2 = eVar;
        if (eVar2 != null) {
            chatActivityEnterView.P3 = new wz1(this, chatActivityEnterView.getContext(), eVar2, kecVar, chatActivityEnterView.K4);
            e02 e02Var = chatActivityEnterView.O3;
            if (e02Var != null) {
                e02Var.o(true);
            }
            eVar2.showDialog(chatActivityEnterView.P3);
        }
    }

    @Override
    public final boolean h() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (chatActivityEnterView.F3 == djc.h(chatActivityEnterView.R).e()) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        rx6.d0(chatActivityEnterView.R).i2(chatActivityEnterView.D3, stickerSetCovered, 0, chatActivityEnterView.E3, false, false);
    }

    @Override
    public final void j(int i) {
        boolean z;
        int i2 = ChatActivityEnterView.W7;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.Y1(i, true);
        if (i != 0) {
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            chatActivityEnterView.Z1(true, true, false, z);
        }
        if (chatActivityEnterView.n4 && chatActivityEnterView.G2 == 2) {
            chatActivityEnterView.R();
        }
    }

    @Override
    public final boolean k() {
        return true;
    }

    @Override
    public final boolean l() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        TextView textView = chatActivityEnterView.v7;
        if (textView == null) {
            textView = chatActivityEnterView.F0;
        }
        if (textView == null || textView.length() == 0) {
            return false;
        }
        textView.dispatchKeyEvent(new KeyEvent(0, 67));
        return true;
    }

    @Override
    public final void m(String str) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        EditText editText = chatActivityEnterView.v7;
        if (editText == null) {
            editText = chatActivityEnterView.F0;
        }
        if (editText == null) {
            return;
        }
        int selectionEnd = editText.getSelectionEnd();
        if (selectionEnd < 0) {
            selectionEnd = 0;
        }
        try {
            try {
                chatActivityEnterView.H3 = (byte) 2;
                CharSequence m = ay3.m(str, editText.getPaint().getFontMetricsInt(), false, null, 0);
                editText.setText(editText.getText().insert(selectionEnd, m));
                int length = selectionEnd + m.length();
                editText.setSelection(length, length);
            } catch (Exception e) {
                lf4.g(e, true);
            }
        } finally {
            chatActivityEnterView.H3 = (byte) 0;
        }
    }

    @Override
    public final void n() {
        Activity activity;
        ChatActivityEnterView chatActivityEnterView = this.a;
        hw1 hw1Var = chatActivityEnterView.E3;
        if (hw1Var != null && (activity = chatActivityEnterView.D3) != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.K4, activity);
            String M0 = jh6.M0(2131752027, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131752028, null);
            alertDialog$Builder.j(jh6.M0(2131752058, null), new bf1(this, (byte) 13));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            hw1Var.showDialog(ceVar);
        }
    }

    @Override
    public final float o() {
        return this.a.x0;
    }

    @Override
    public final void p() {
        e eVar = this.a.E3;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        eVar.showDialog(new os8(eVar, 11, false));
    }

    @Override
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        rx6.d0(chatActivityEnterView.R).i2(chatActivityEnterView.D3, stickerSetCovered, 2, chatActivityEnterView.E3, false, false);
    }

    @Override
    public final void r(int i) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.O3.A();
        e02 e02Var = chatActivityEnterView.O3;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        e02Var.Q1(z);
        chatActivityEnterView.post(chatActivityEnterView.h4);
    }

    @Override
    public final void s(ArrayList arrayList) {
        hw1 hw1Var = this.a.E3;
        if (hw1Var != null) {
            hw1Var.presentFragment(new StickersActivity(5, arrayList));
        }
    }

    @Override
    public final void t() {
        this.a.invalidate();
    }

    @Override
    public final void u(View view, Object obj, String str, Object obj2, boolean z, int i, int i2) {
        B(view, obj, str, obj2, z, i, i2, null, false);
    }

    @Override
    public final void v() {
        hw1 hw1Var = this.a.E3;
        if (hw1Var != null) {
            hw1Var.presentFragment(new StickersActivity(0, null));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        hw3 hw3Var = chatActivityEnterView.v7;
        if (hw3Var == null) {
            hw3Var = chatActivityEnterView.F0;
        }
        am.f3(new du0(this, hw3Var, str, document, j, z));
    }

    @Override
    public final void x(View view, TLRPC.Document document, String str, Object obj, y97 y97Var, boolean z, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        j02 j02Var = chatActivityEnterView.G0;
        if (!chatActivityEnterView.S7) {
            wz1 wz1Var = chatActivityEnterView.P3;
            if (wz1Var != null) {
                wz1Var.dismiss();
                chatActivityEnterView.P3 = null;
            }
            if (chatActivityEnterView.H0 > 0 && !c()) {
                e02 e02Var = chatActivityEnterView.O3;
                if (e02Var != null) {
                    if (view == null) {
                        view = j02Var;
                    }
                    e02Var.e1(view, ((kua) j02Var.c).getText(), true);
                    return;
                }
                return;
            }
            if (chatActivityEnterView.o4) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Y1(0, true);
                    tz1 tz1Var = chatActivityEnterView.V0;
                    long j = -1;
                    if (document != null) {
                        int i2 = 0;
                        while (true) {
                            if (i2 >= document.attributes.size()) {
                                break;
                            }
                            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i2);
                            if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                                TLRPC.InputStickerSet inputStickerSet = documentAttribute.stickerset;
                                if (!(inputStickerSet instanceof TLRPC.TL_inputStickerSetEmpty)) {
                                    j = inputStickerSet.id;
                                }
                            } else {
                                i2++;
                            }
                        }
                    }
                    tz1Var.r(j, true);
                    chatActivityEnterView.V0.z();
                }
                chatActivityEnterView.Z1(false, true, false, true);
            }
            chatActivityEnterView.e(document, str, obj, y97Var, false, z, i, 0);
            if (fi3.B(chatActivityEnterView.F3) && ca7.t3(document, false)) {
                li7.s1(chatActivityEnterView.S.a).F4(obj, document);
            }
        }
    }

    @Override
    public final void y(long j) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        hw1 hw1Var = chatActivityEnterView.E3;
        if (hw1Var != null) {
            if (am.R1()) {
                chatActivityEnterView.M0(false);
            }
            zi5 zi5Var = new zi5(j);
            zi5Var.k0(chatActivityEnterView.S2);
            hw1Var.presentFragment(zi5Var);
        }
    }

    @Override
    public final boolean z() {
        if (this.a.G2 != 0) {
            return true;
        }
        return false;
    }
}
