package defpackage;

import android.view.ViewGroup;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
public final class xa1 extends na1 {
    public final ab1 n;

    public xa1(ab1 ab1Var) {
        super(ab1Var, 3);
        this.n = ab1Var;
    }

    @Override
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        boolean z2;
        float f;
        ra1 ra1Var = (ra1) vp9Var.a;
        wxa wxaVar = (wxa) ra1Var.b.getChildAt(0);
        ga1 ga1Var = ((ta1) this.e.get(i)).d;
        if (ga1Var == ra1Var.getTag()) {
            z = true;
        } else {
            z = false;
        }
        if (i != this.e.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        ra1Var.setTag(ga1Var);
        ab1 ab1Var = this.n;
        fi7 fi7Var = ga1Var.f;
        if (fi7Var == null) {
            TLRPC.TL_message tL_message = new TLRPC.TL_message();
            tL_message.out = true;
            tL_message.id = i;
            tL_message.peer_id = new TLRPC.TL_peerUser();
            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
            tL_message.from_id = tL_peerUser;
            TLRPC.Peer peer = tL_message.peer_id;
            long e = hwc.h(ab1Var.e.getCurrentAccount()).e();
            tL_peerUser.user_id = e;
            peer.user_id = e;
            tL_message.date = (int) (System.currentTimeMillis() / 1000);
            tL_message.message = "";
            tL_message.attachPath = ga1Var.a.getPath();
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message.media = tL_messageMediaDocument;
            tL_messageMediaDocument.flags |= 3;
            tL_messageMediaDocument.document = new TLRPC.TL_document();
            tL_message.flags |= 768;
            tL_message.dialog_id = ga1Var.b;
            String F = ok4.F(ga1Var.a);
            TLRPC.Document document = tL_message.media.document;
            document.id = 0L;
            document.access_hash = 0L;
            document.file_reference = new byte[0];
            document.date = tL_message.date;
            if (F.length() <= 0) {
                F = "mp3";
            }
            document.mime_type = "audio/".concat(F);
            TLRPC.Document document2 = tL_message.media.document;
            document2.size = ga1Var.c;
            document2.dc_id = 0;
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            if (ga1Var.e == null) {
                x16 x16Var = new x16();
                ga1Var.e = x16Var;
                x16Var.b = true;
                Utilities.e.b(new ky0(ab1Var, ga1Var, tL_documentAttributeAudio, (byte) 10));
            }
            tL_documentAttributeAudio.flags |= 3;
            tL_message.media.document.attributes.add(tL_documentAttributeAudio);
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = ga1Var.a.getName();
            tL_message.media.document.attributes.add(tL_documentAttributeFilename);
            fi7 fi7Var2 = new fi7(ab1Var.e.getCurrentAccount(), tL_message, false, false);
            ga1Var.f = fi7Var2;
            fi7Var2.z0 = true;
            fi7Var = fi7Var2;
        }
        wxaVar.f(fi7Var, z2);
        boolean z3 = ga1Var.e.b;
        boolean z4 = !z3;
        if (!z) {
            if (!z3) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            wxaVar.k0 = f;
        }
        if (wxaVar.j0 != z4) {
            wxaVar.j0 = z4;
            wxaVar.invalidate();
        }
        ra1Var.d = z2;
        ra1Var.c.setText(cn.j0(ga1Var.c, false, false));
        ra1Var.a.a(this.n.h.j.contains(ga1Var), z);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        ra1 ra1Var = new ra1(this, viewGroup.getContext(), (byte) 1);
        ra1Var.e = (byte) 3;
        wa1 wa1Var = new wa1(this, viewGroup.getContext(), ra1Var);
        wa1Var.setCheckForButtonPress(true);
        ra1Var.b.addView(wa1Var);
        return new vp9(ra1Var);
    }
}
