package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import java.net.URLDecoder;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class wa8 extends adb {
    public final gib x0;
    public final w73 y0;
    public final nb8 z0;

    public wa8(nb8 nb8Var, Context context, w73 w73Var, gib gibVar, w73 w73Var2) {
        super(context, w73Var);
        this.z0 = nb8Var;
        this.x0 = gibVar;
        this.y0 = w73Var2;
    }

    @Override
    public final void F(om omVar) {
        if (omVar != null) {
            nb8 nb8Var = this.z0;
            if (nb8Var.K1 != null) {
                TLRPC.Document document = omVar.document;
                if (document == null) {
                    document = dm.e(nb8Var.w2, omVar.documentId);
                }
                if (document != null) {
                    sa8 sa8Var = nb8Var.W0;
                    w73 w73Var = this.y0;
                    t31 h = new b41(sa8Var, w73Var).h(document, 2, new br7(this, this.x0, w73Var, (byte) 2));
                    if (h != null) {
                        h.a = 1;
                        h.k(true);
                    }
                }
            }
        }
    }

    @Override
    public final void G(CharacterStyle characterStyle, View view) {
        gib gibVar = this.x0;
        e eVar = gibVar.f;
        boolean z = characterStyle instanceof iec;
        nb8 nb8Var = this.z0;
        if (z) {
            TLRPC.User X1 = yg7.s1(nb8Var.w2).X1(Utilities.A(((iec) characterStyle).getURL()));
            if (X1 != null) {
                yg7.s1(nb8Var.w2).H3(X1, null, eVar, 0);
            }
        } else if (characterStyle instanceof fec) {
            String url = ((fec) characterStyle).getURL();
            if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
                if (url.contains("@")) {
                    gibVar.L(new ni5(url, null));
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("type", 3);
                bundle.putString("hashtag", url);
                gibVar.L(new cq6(bundle, null));
                return;
            }
            String c = k11.c(url);
            if (c != null) {
                String lowerCase = c.toLowerCase();
                if (url.startsWith("@")) {
                    yg7.s1(nb8Var.w2).G3(lowerCase, eVar, 0, null);
                    return;
                } else {
                    M(0, url, characterStyle, false);
                    return;
                }
            }
            M(0, url, characterStyle, false);
        } else if (characterStyle instanceof URLSpan) {
            M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof hec);
        } else if (characterStyle instanceof eec) {
            ((eec) characterStyle).a();
            new b41(nb8Var.W0, this.y0).i(of6.M0(2131743833, null)).j();
        } else if (characterStyle instanceof ClickableSpan) {
            ((ClickableSpan) characterStyle).onClick(view);
        }
    }

    @Override
    public final void H(final URLSpan uRLSpan, final View view, ncb ncbVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = k11.x(parse, null, null, k11.a(parse.getHost()), null);
            } catch (Exception e) {
                ue4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            ue4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final w73 w73Var = this.y0;
        ky0 ky0Var = new ky0(1, (rtb) w73Var, context, false);
        ky0Var.F();
        ky0Var.O = str;
        ky0Var.P = false;
        ky0Var.Q = true;
        nb8 nb8Var = this.z0;
        mb8 mb8Var = nb8Var.I1;
        CharSequence[] charSequenceArr = (mb8Var == null || mb8Var.a()) ? new CharSequence[]{of6.M0(2131747531, null), of6.M0(2131751724, null)} : new CharSequence[]{of6.M0(2131747531, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                wa8 wa8Var = wa8.this;
                if (i == 0) {
                    wa8Var.G(uRLSpan, view);
                } else if (i == 1) {
                    ol.g(url);
                    new b41(wa8Var.z0.W0, w73Var).k(false).j();
                }
            }
        };
        ky0Var.L = charSequenceArr;
        ky0Var.K = onClickListener;
        ky0Var.G0 = new o1(ncbVar, (byte) 29);
        ky0Var.H(wtb.v0(wtb.h5, w73Var));
        ((xhb) nb8Var.K1).h(ky0Var);
    }

    @Override
    public final void I(vcb vcbVar) {
        if (vcbVar == null) {
            return;
        }
        final TLRPC.Document document = vcbVar.g;
        nb8 nb8Var = this.z0;
        gib gibVar = this.x0;
        final w73 w73Var = this.y0;
        if (document != null) {
            by5 I = by5.I(gibVar.w, w73Var, nb8Var.E0);
            I.i = (byte) 3;
            I.d0(-ol.M(8.0f), 0.0f);
            I.l(2131232359, of6.M0(2131744365, null), new Runnable(this) {
                public final wa8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    w73 w73Var2 = w73Var;
                    TLRPC.Document document2 = document;
                    wa8 wa8Var = this.b;
                    switch (b) {
                        case 0:
                            nb8 nb8Var2 = wa8Var.z0;
                            cda B = cda.B(nb8Var2.w2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = xgc.h(nb8Var2.w2).e();
                            mb8 mb8Var = nb8Var2.I1;
                            if (mb8Var != null) {
                                storyItem = mb8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(ada.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new b41(nb8Var2.W0, w73Var2).Q(2131624187, 36, ol.O2(of6.M0(2131744364, null), -1, 2, new rc((byte) 15), null)).k(true);
                            return;
                        default:
                            nb8 nb8Var3 = wa8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.y().R0 != null && MediaController.y().R0.b == xgc.h(nb8Var3.w2).e()) {
                                tg7 tg7Var = MediaController.y().R0;
                                tg7Var.c.add(0, tg7Var.d(document2));
                                tg7Var.e();
                            }
                            ConnectionsManager.getInstance(nb8Var3.w2).sendRequest(tL_account_saveMusic, null);
                            new b41(nb8Var3.W0, w73Var2).Q(2131624058, 36, of6.M0(2131744366, null)).k(true);
                            return;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(2131232409, of6.M0(2131744367, null), new Runnable(this) {
                public final wa8 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    w73 w73Var2 = w73Var;
                    TLRPC.Document document2 = document;
                    wa8 wa8Var = this.b;
                    switch (b) {
                        case 0:
                            nb8 nb8Var2 = wa8Var.z0;
                            cda B = cda.B(nb8Var2.w2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = xgc.h(nb8Var2.w2).e();
                            mb8 mb8Var = nb8Var2.I1;
                            if (mb8Var != null) {
                                storyItem = mb8Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(ada.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new b41(nb8Var2.W0, w73Var2).Q(2131624187, 36, ol.O2(of6.M0(2131744364, null), -1, 2, new rc((byte) 15), null)).k(true);
                            return;
                        default:
                            nb8 nb8Var3 = wa8Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.y().R0 != null && MediaController.y().R0.b == xgc.h(nb8Var3.w2).e()) {
                                tg7 tg7Var = MediaController.y().R0;
                                tg7Var.c.add(0, tg7Var.d(document2));
                                tg7Var.e();
                            }
                            ConnectionsManager.getInstance(nb8Var3.w2).sendRequest(tL_account_saveMusic, null);
                            new b41(nb8Var3.W0, w73Var2).Q(2131624058, 36, of6.M0(2131744366, null)).k(true);
                            return;
                    }
                }
            }, false);
            I.c0();
        } else if (vcbVar.e && vcbVar.b != null && vcbVar.d != null) {
            Bundle bundle = new Bundle();
            int i = (vcbVar.b.longValue() > 0L ? 1 : (vcbVar.b.longValue() == 0L ? 0 : -1));
            Long l = vcbVar.b;
            if (i >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", vcbVar.d.intValue());
            gibVar.L(new bw1(bundle));
        } else if (vcbVar.b != null && vcbVar.c != null) {
            yg7.s1(nb8Var.w2).O1().f0(vcbVar.c.intValue(), vcbVar.b.longValue(), new iv0(this, vcbVar, gibVar, w73Var, (byte) 14));
        } else {
            t31 Q = new b41(nb8Var.W0, w73Var).Q(2131624012, 36, of6.M0(2131744304, null));
            Q.a = 3;
            Q.k(true);
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        osb osbVar;
        if (!z && !ol.E3(str)) {
            if (i == 0) {
                k11.s(getContext(), Uri.parse(str), true, true, null);
                return;
            } else if (i == 1) {
                k11.s(getContext(), Uri.parse(str), false, false, null);
                return;
            } else if (i == 2) {
                k11.s(getContext(), Uri.parse(str), false, true, null);
                return;
            } else {
                return;
            }
        }
        w73 w73Var = this.y0;
        gib gibVar = this.x0;
        if (i != 0 && i != 2) {
            if (i == 1) {
                qj.o0(gibVar.f, str, true, true, false, false, null, null, w73Var);
                return;
            }
            return;
        }
        if ((characterStyle instanceof hec) && (osbVar = ((hec) characterStyle).a) != null && (osbVar.a & 1024) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        qj.o0(gibVar.f, str, true, true, true, z2, null, null, w73Var);
    }
}
