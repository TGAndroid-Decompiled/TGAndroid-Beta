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
public final class w78 extends v9b {
    public final cfb x0;
    public final g63 y0;
    public final m88 z0;

    public w78(m88 m88Var, Context context, g63 g63Var, cfb cfbVar, g63 g63Var2) {
        super(context, g63Var);
        this.z0 = m88Var;
        this.x0 = cfbVar;
        this.y0 = g63Var2;
    }

    @Override
    public final void F(gm gmVar) {
        if (gmVar != null) {
            m88 m88Var = this.z0;
            if (m88Var.A1 != null) {
                TLRPC.Document document = gmVar.document;
                if (document == null) {
                    document = vl.e(m88Var.m2, gmVar.documentId);
                }
                if (document != null) {
                    s78 s78Var = m88Var.M0;
                    g63 g63Var = this.y0;
                    w21 h = new e31(s78Var, g63Var).h(document, 2, new uu7(this, this.x0, g63Var, (byte) 1));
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
        cfb cfbVar = this.x0;
        e eVar = cfbVar.f;
        boolean z = characterStyle instanceof abc;
        m88 m88Var = this.z0;
        if (z) {
            TLRPC.User X1 = ce7.s1(m88Var.m2).X1(Utilities.A(((abc) characterStyle).getURL()));
            if (X1 != null) {
                ce7.s1(m88Var.m2).I3(X1, null, eVar, 0);
            }
        } else if (characterStyle instanceof xac) {
            String url = ((xac) characterStyle).getURL();
            if (url != null && (url.startsWith("#") || url.startsWith("$"))) {
                if (url.contains("@")) {
                    cfbVar.L(new sf5(url, null));
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putInt("type", 3);
                bundle.putString("hashtag", url);
                cfbVar.L(new jn6(bundle, null));
                return;
            }
            String c = n01.c(url);
            if (c != null) {
                String lowerCase = c.toLowerCase();
                if (url.startsWith("@")) {
                    ce7.s1(m88Var.m2).H3(lowerCase, eVar, 0, null);
                    return;
                } else {
                    M(0, url, characterStyle, false);
                    return;
                }
            }
            M(0, url, characterStyle, false);
        } else if (characterStyle instanceof URLSpan) {
            M(2, ((URLSpan) characterStyle).getURL(), characterStyle, characterStyle instanceof zac);
        } else if (characterStyle instanceof wac) {
            ((wac) characterStyle).a();
            new e31(m88Var.M0, this.y0).i(sc6.M0(2131743839, null)).j();
        } else if (characterStyle instanceof ClickableSpan) {
            ((ClickableSpan) characterStyle).onClick(view);
        }
    }

    @Override
    public final void H(final URLSpan uRLSpan, final View view, epa epaVar) {
        String str;
        final String url = uRLSpan.getURL();
        String url2 = uRLSpan.getURL();
        try {
            try {
                Uri parse = Uri.parse(url2);
                url2 = n01.x(parse, null, null, n01.a(parse.getHost()), null);
            } catch (Exception e) {
                yc4.g(e, false);
            }
            str = URLDecoder.decode(url2.replaceAll("\\+", "%2b"), "UTF-8");
        } catch (Exception e2) {
            yc4.g(e2, true);
            str = url2;
        }
        try {
            performHapticFeedback(0, 1);
        } catch (Exception unused) {
        }
        Context context = getContext();
        final g63 g63Var = this.y0;
        nx0 nx0Var = new nx0(1, (kqb) g63Var, context, false);
        nx0Var.J();
        nx0Var.P = str;
        nx0Var.Q = false;
        nx0Var.R = true;
        m88 m88Var = this.z0;
        l88 l88Var = m88Var.y1;
        CharSequence[] charSequenceArr = (l88Var == null || l88Var.a()) ? new CharSequence[]{sc6.M0(2131747536, null), sc6.M0(2131751724, null)} : new CharSequence[]{sc6.M0(2131747536, null)};
        DialogInterface.OnClickListener onClickListener = new DialogInterface.OnClickListener() {
            @Override
            public final void onClick(DialogInterface dialogInterface, int i) {
                w78 w78Var = w78.this;
                if (i == 0) {
                    w78Var.G(uRLSpan, view);
                } else if (i == 1) {
                    gl.g(url);
                    new e31(w78Var.z0.M0, g63Var).k(false).j();
                }
            }
        };
        nx0Var.M = charSequenceArr;
        nx0Var.L = onClickListener;
        nx0Var.I0 = new o1(epaVar, (byte) 28);
        nx0Var.K(pqb.v0(pqb.h5, g63Var));
        ((teb) m88Var.A1).h(nx0Var);
    }

    @Override
    public final void I(q9b q9bVar) {
        if (q9bVar == null) {
            return;
        }
        final TLRPC.Document document = q9bVar.g;
        m88 m88Var = this.z0;
        cfb cfbVar = this.x0;
        final g63 g63Var = this.y0;
        if (document != null) {
            gv5 I = gv5.I(cfbVar.w, g63Var, m88Var.u0);
            I.i = (byte) 3;
            I.d0(-gl.M(8.0f), 0.0f);
            I.l(2131232359, sc6.M0(2131744371, null), new Runnable(this) {
                public final w78 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    g63 g63Var2 = g63Var;
                    TLRPC.Document document2 = document;
                    w78 w78Var = this.b;
                    switch (b) {
                        case 0:
                            m88 m88Var2 = w78Var.z0;
                            eaa B = eaa.B(m88Var2.m2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = pdc.h(m88Var2.m2).e();
                            l88 l88Var = m88Var2.y1;
                            if (l88Var != null) {
                                storyItem = l88Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(caa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new e31(m88Var2.M0, g63Var2).Q(2131624187, 36, gl.O2(sc6.M0(2131744370, null), -1, 2, new jc((byte) 15), null)).k(true);
                            return;
                        default:
                            m88 m88Var3 = w78Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == pdc.h(m88Var3.m2).e()) {
                                xd7 xd7Var = MediaController.z().R0;
                                xd7Var.c.add(0, xd7Var.d(document2));
                                xd7Var.e();
                            }
                            ConnectionsManager.getInstance(m88Var3.m2).sendRequest(tL_account_saveMusic, null);
                            new e31(m88Var3.M0, g63Var2).Q(2131624058, 36, sc6.M0(2131744372, null)).k(true);
                            return;
                    }
                }
            }, document instanceof TLRPC.TL_document);
            I.b(2131232409, sc6.M0(2131744373, null), new Runnable(this) {
                public final w78 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    TL_stories.StoryItem storyItem;
                    byte b = r4;
                    g63 g63Var2 = g63Var;
                    TLRPC.Document document2 = document;
                    w78 w78Var = this.b;
                    switch (b) {
                        case 0:
                            m88 m88Var2 = w78Var.z0;
                            eaa B = eaa.B(m88Var2.m2);
                            TLRPC.TL_document tL_document = (TLRPC.TL_document) document2;
                            long e = pdc.h(m88Var2.m2).e();
                            l88 l88Var = m88Var2.y1;
                            if (l88Var != null) {
                                storyItem = l88Var.a;
                            } else {
                                storyItem = null;
                            }
                            B.q0(caa.f(tL_document, null, null, e, null, null, null, null, null, null, false, 0, 0, 0, storyItem, null, false));
                            new e31(m88Var2.M0, g63Var2).Q(2131624187, 36, gl.O2(sc6.M0(2131744370, null), -1, 2, new jc((byte) 15), null)).k(true);
                            return;
                        default:
                            m88 m88Var3 = w78Var.z0;
                            TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                            TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                            tL_account_saveMusic.id = tL_inputDocument;
                            tL_inputDocument.id = document2.id;
                            tL_inputDocument.access_hash = document2.access_hash;
                            tL_inputDocument.file_reference = document2.file_reference;
                            if (MediaController.z().R0 != null && MediaController.z().R0.b == pdc.h(m88Var3.m2).e()) {
                                xd7 xd7Var = MediaController.z().R0;
                                xd7Var.c.add(0, xd7Var.d(document2));
                                xd7Var.e();
                            }
                            ConnectionsManager.getInstance(m88Var3.m2).sendRequest(tL_account_saveMusic, null);
                            new e31(m88Var3.M0, g63Var2).Q(2131624058, 36, sc6.M0(2131744372, null)).k(true);
                            return;
                    }
                }
            }, false);
            I.c0();
        } else if (q9bVar.e && q9bVar.b != null && q9bVar.d != null) {
            Bundle bundle = new Bundle();
            int i = (q9bVar.b.longValue() > 0L ? 1 : (q9bVar.b.longValue() == 0L ? 0 : -1));
            Long l = q9bVar.b;
            if (i >= 0) {
                bundle.putLong("user_id", l.longValue());
            } else {
                bundle.putLong("chat_id", -l.longValue());
            }
            bundle.putInt("message_id", q9bVar.d.intValue());
            cfbVar.L(new cv1(bundle));
        } else if (q9bVar.b != null && q9bVar.c != null) {
            ce7.s1(m88Var.m2).O1().f0(q9bVar.c.intValue(), q9bVar.b.longValue(), new ku0(this, q9bVar, cfbVar, g63Var, (byte) 14));
        } else {
            w21 Q = new e31(m88Var.M0, g63Var).Q(2131624012, 36, sc6.M0(2131744310, null));
            Q.a = 3;
            Q.k(true);
        }
    }

    public final void M(int i, String str, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        hpb hpbVar;
        if (!z && !gl.E3(str)) {
            if (i == 0) {
                n01.s(getContext(), Uri.parse(str), true, true, null);
                return;
            } else if (i == 1) {
                n01.s(getContext(), Uri.parse(str), false, false, null);
                return;
            } else if (i == 2) {
                n01.s(getContext(), Uri.parse(str), false, true, null);
                return;
            } else {
                return;
            }
        }
        g63 g63Var = this.y0;
        cfb cfbVar = this.x0;
        if (i != 0 && i != 2) {
            if (i == 1) {
                ij.o0(cfbVar.f, str, true, true, false, false, null, null, g63Var);
                return;
            }
            return;
        }
        if ((characterStyle instanceof zac) && (hpbVar = ((zac) characterStyle).a) != null && (hpbVar.a & 1024) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        ij.o0(cfbVar.f, str, true, true, true, z2, null, null, g63Var);
    }
}
