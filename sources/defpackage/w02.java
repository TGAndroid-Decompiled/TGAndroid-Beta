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
public final class w02 implements j74 {
    public final ChatActivityEnterView a;

    public w02(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override
    public final boolean A() {
        return this.a.r4;
    }

    public final void B(View view, Object obj, String str, Object obj2, boolean z, int i, int i2, p07 p07Var, boolean z2) {
        k12 k12Var;
        ChatActivityEnterView chatActivityEnterView = this.a;
        k12 k12Var2 = chatActivityEnterView.J0;
        zw1 zw1Var = chatActivityEnterView.H3;
        ow1 ow1Var = chatActivityEnterView.N3;
        if (ow1Var != null && zw1Var != null && ow1Var.f) {
            zw1Var.Ac();
        } else if (d() && i == 0) {
            ek.I(chatActivityEnterView.G3, zw1Var.a(), new t02(this, view, obj, str, obj2, p07Var, z2), chatActivityEnterView.N4);
        } else if (chatActivityEnterView.K0 > 0 && !d()) {
            c12 c12Var = chatActivityEnterView.R3;
            if (c12Var != null) {
                if (view != null) {
                    k12Var = view;
                } else {
                    k12Var = k12Var2;
                }
                c12Var.N0(k12Var, ((t3b) k12Var2.c).getText(), true);
            }
        } else {
            ek.X(chatActivityEnterView.U, chatActivityEnterView.I3, 1, new nx1(this, obj, p07Var, z, i, i2, z2, str, obj2));
        }
    }

    @Override
    public final long a() {
        return this.a.I3;
    }

    @Override
    public final boolean b() {
        zw1 zw1Var = this.a.H3;
        if (zw1Var != null && zw1Var.S4()) {
            return true;
        }
        return false;
    }

    @Override
    public final void c(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        v02 v02Var = chatActivityEnterView.S3;
        if (v02Var != null && !v02Var.L) {
            v02Var.m1.b(stickerSet, inputStickerSet);
            return;
        }
        e eVar = chatActivityEnterView.H3;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        e eVar2 = eVar;
        if (eVar2 != null && chatActivityEnterView.G3 != null) {
            if (stickerSet != null) {
                inputStickerSet = new TLRPC.TL_inputStickerSetID();
                inputStickerSet.access_hash = stickerSet.access_hash;
                inputStickerSet.id = stickerSet.id;
            }
            lmb lmbVar = new lmb(chatActivityEnterView.G3, eVar2, inputStickerSet, null, chatActivityEnterView, chatActivityEnterView.N4);
            eVar2.showDialog(lmbVar);
            if (z) {
                lmbVar.C0();
            }
        }
    }

    @Override
    public final boolean d() {
        zw1 zw1Var = this.a.H3;
        if (zw1Var != null && zw1Var.a8()) {
            return true;
        }
        return false;
    }

    @Override
    public final void e(Object obj, Object obj2) {
        File file;
        ChatActivityEnterView chatActivityEnterView = this.a;
        zw1 zw1Var = chatActivityEnterView.H3;
        if (zw1Var != null) {
            PhotoViewer.q0().T1(null, zw1Var, zw1Var.Ka);
            if (obj instanceof TLRPC.Document) {
                kj4.H(chatActivityEnterView.U);
                file = kj4.K((TLRPC.Document) obj);
            } else {
                file = null;
            }
            if (file != null) {
                File file2 = new File(kj4.A(4), file.getName());
                if (!file.exists()) {
                    if (file2.exists()) {
                        file = file2;
                    } else {
                        return;
                    }
                }
                ArrayList arrayList = new ArrayList();
                p07 p07Var = new p07(0, file.getAbsolutePath(), 0, false, 0, 0);
                p07Var.a = null;
                p07Var.b = true;
                arrayList.add(p07Var);
                PhotoViewer.q0().o1(arrayList, 0, 12, false, new u02(this, obj, obj2, p07Var), chatActivityEnterView.H3);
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
    public final void g(epc epcVar) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        e eVar = chatActivityEnterView.H3;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        e eVar2 = eVar;
        if (eVar2 != null) {
            chatActivityEnterView.S3 = new v02(this, chatActivityEnterView.getContext(), eVar2, epcVar, chatActivityEnterView.N4);
            c12 c12Var = chatActivityEnterView.R3;
            if (c12Var != null) {
                c12Var.j(true);
            }
            eVar2.showDialog(chatActivityEnterView.S3);
        }
    }

    @Override
    public final boolean h() {
        ChatActivityEnterView chatActivityEnterView = this.a;
        if (chatActivityEnterView.I3 == ztc.h(chatActivityEnterView.U).e()) {
            return true;
        }
        return false;
    }

    @Override
    public final void i(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        l47.d0(chatActivityEnterView.U).i2(chatActivityEnterView.G3, stickerSetCovered, 0, chatActivityEnterView.H3, false, false);
    }

    @Override
    public final void j(int i) {
        boolean z;
        float f = ChatActivityEnterView.j9;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.b2(i, true);
        if (i != 0) {
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            chatActivityEnterView.c2(true, true, false, z);
        }
        if (chatActivityEnterView.q4 && chatActivityEnterView.J2 == 2) {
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
        TextView textView = chatActivityEnterView.G8;
        if (textView == null) {
            textView = chatActivityEnterView.I0;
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
        EditText editText = chatActivityEnterView.G8;
        if (editText == null) {
            editText = chatActivityEnterView.I0;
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
                chatActivityEnterView.K3 = (byte) 2;
                CharSequence m = m14.m(str, editText.getPaint().getFontMetricsInt(), false, null, 0);
                editText.setText(editText.getText().insert(selectionEnd, m));
                int length = selectionEnd + m.length();
                editText.setSelection(length, length);
            } catch (Exception e) {
                pj4.g(e, true);
            }
        } finally {
            chatActivityEnterView.K3 = (byte) 0;
        }
    }

    @Override
    public final void n() {
        Activity activity;
        ChatActivityEnterView chatActivityEnterView = this.a;
        zw1 zw1Var = chatActivityEnterView.H3;
        if (zw1Var != null && (activity = chatActivityEnterView.G3) != null) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, chatActivityEnterView.N4, activity);
            String M0 = on6.M0(2131752027, null);
            ee eeVar = alertDialog$Builder.a;
            eeVar.V = M0;
            eeVar.X = on6.M0(2131752028, null);
            alertDialog$Builder.j(on6.M0(2131752058, null), new wf1(this, (byte) 12));
            alertDialog$Builder.g(on6.M0(2131752564, null), null);
            zw1Var.showDialog(eeVar);
        }
    }

    @Override
    public final float o() {
        return this.a.A0;
    }

    @Override
    public final void p() {
        e eVar = this.a.H3;
        if (eVar == null) {
            eVar = LaunchActivity.Q();
        }
        eVar.showDialog(new m09(eVar, 11, false));
    }

    @Override
    public final void q(TLRPC.StickerSetCovered stickerSetCovered) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        l47.d0(chatActivityEnterView.U).i2(chatActivityEnterView.G3, stickerSetCovered, 2, chatActivityEnterView.H3, false, false);
    }

    @Override
    public final void r(int i) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.R3.w();
        c12 c12Var = chatActivityEnterView.R3;
        if (i == 3) {
            z = true;
        } else {
            z = false;
        }
        c12Var.o1(z);
        chatActivityEnterView.post(chatActivityEnterView.k4);
    }

    @Override
    public final void s(ArrayList arrayList) {
        zw1 zw1Var = this.a.H3;
        if (zw1Var != null) {
            zw1Var.presentFragment(new StickersActivity(5, arrayList));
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
        zw1 zw1Var = this.a.H3;
        if (zw1Var != null) {
            zw1Var.presentFragment(new StickersActivity(0, null));
        }
    }

    @Override
    public final void w(long j, TLRPC.Document document, String str, boolean z) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        lz3 lz3Var = chatActivityEnterView.G8;
        if (lz3Var == null) {
            lz3Var = chatActivityEnterView.I0;
        }
        cm.f3(new ru0(this, lz3Var, str, document, j, z));
    }

    @Override
    public final void x(View view, TLRPC.Document document, String str, Object obj, qg7 qg7Var, boolean z, int i) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        k12 k12Var = chatActivityEnterView.J0;
        if (!chatActivityEnterView.f9) {
            v02 v02Var = chatActivityEnterView.S3;
            if (v02Var != null) {
                v02Var.dismiss();
                chatActivityEnterView.S3 = null;
            }
            if (chatActivityEnterView.K0 > 0 && !d()) {
                c12 c12Var = chatActivityEnterView.R3;
                if (c12Var != null) {
                    if (view == null) {
                        view = k12Var;
                    }
                    c12Var.N0(view, ((t3b) k12Var.c).getText(), true);
                    return;
                }
                return;
            }
            if (chatActivityEnterView.r4) {
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.b2(0, true);
                    s02 s02Var = chatActivityEnterView.Y0;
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
                    s02Var.q(j, true);
                    chatActivityEnterView.Y0.y();
                }
                chatActivityEnterView.c2(false, true, false, true);
            }
            chatActivityEnterView.e(document, str, obj, qg7Var, false, z, i, 0);
            if (gl3.B(chatActivityEnterView.I3) && ug7.x3(document, false)) {
                ep7.s1(chatActivityEnterView.V.a).F4(obj, document);
            }
        }
    }

    @Override
    public final void y(long j) {
        ChatActivityEnterView chatActivityEnterView = this.a;
        zw1 zw1Var = chatActivityEnterView.H3;
        if (zw1Var != null) {
            if (cm.R1()) {
                chatActivityEnterView.P0(false);
            }
            ro5 ro5Var = new ro5(j);
            ro5Var.q0(chatActivityEnterView.V2);
            zw1Var.presentFragment(ro5Var);
        }
    }

    @Override
    public final boolean z() {
        if (this.a.J2 != 0) {
            return true;
        }
        return false;
    }
}
