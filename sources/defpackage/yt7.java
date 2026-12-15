package defpackage;

import android.app.Activity;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.URLSpan;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
public final class yt7 {
    public final jt7 a;
    public final rxb b;
    public final rs6 c;
    public hu1 d;

    public yt7(jt7 jt7Var, rxb rxbVar, rs6 rs6Var) {
        this.a = jt7Var;
        this.b = rxbVar;
        this.c = rs6Var;
    }

    public final ij7 a() {
        return ij7.s1(this.a.getCurrentAccount());
    }

    public final void b(xa7 xa7Var, cic cicVar) {
        if (xa7Var != null) {
            TLRPC.Message message = xa7Var.k;
            if (message == null || !message.noforwards) {
                ij7 a = a();
                if (a.m2(a.M0(Long.valueOf(-xa7.B0(xa7Var.k))))) {
                    return;
                }
            } else {
                return;
            }
        }
        cicVar.a();
        m41.b0(this.a).i(fi6.M0(2131743750, null)).j();
    }

    public final boolean c(xa7 xa7Var, CharacterStyle characterStyle) {
        if (characterStyle instanceof ClickableSpan) {
            if (((et7) this.c.b).X1(xa7Var, (ClickableSpan) characterStyle)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final hu1 d(dd6 dd6Var, CharacterStyle characterStyle) {
        hu1 hu1Var = this.d;
        if (hu1Var != null) {
            hu1Var.a(true);
            this.d = null;
        }
        if (dd6Var == null || characterStyle == null) {
            return null;
        }
        hu1 hu1Var2 = new hu1(dd6Var, characterStyle);
        this.d = hu1Var2;
        return hu1Var2;
    }

    public final g3a e(q06 q06Var) {
        g3a g3aVar = new g3a(this.a.getParentActivity(), this.b);
        q06Var.p = new ln1(g3aVar, (byte) 0);
        return g3aVar;
    }

    public final void f(dd6 dd6Var, xa7 xa7Var, ArrayList arrayList, CharacterStyle characterStyle, boolean z) {
        boolean z2;
        if (characterStyle != null) {
            e eVar = this.a;
            if (eVar.getParentActivity() != null) {
                if (characterStyle instanceof cic) {
                    b(xa7Var, (cic) characterStyle);
                    return;
                }
                boolean z3 = false;
                if (characterStyle instanceof gic) {
                    TLRPC.User X1 = a().X1(Utilities.A(((gic) characterStyle).getURL()));
                    if (X1 != null) {
                        a().J3(X1, null, eVar, 0);
                    }
                } else if (characterStyle instanceof is4) {
                    is4 is4Var = (is4) characterStyle;
                    j(dd6Var, xa7Var, arrayList, is4Var, is4Var.b);
                } else if (characterStyle instanceof dic) {
                    String url = ((dic) characterStyle).getURL();
                    if (url != null) {
                        if (url.startsWith("tel:")) {
                            l(dd6Var, characterStyle, url.substring(4));
                        } else if (url.startsWith("tonaddress:")) {
                            m(dd6Var, characterStyle, url.substring(11));
                        } else if (url.startsWith("card:")) {
                            i(dd6Var, characterStyle, url.substring(5));
                        } else if (!url.startsWith("/") && !url.startsWith("video") && !url.startsWith("audio")) {
                            String c = v11.c(url);
                            if (c != null) {
                                String lowerCase = c.toLowerCase();
                                if (url.startsWith("@")) {
                                    a().I3(lowerCase, eVar, 0, d(dd6Var, characterStyle));
                                } else {
                                    g(url, characterStyle, dd6Var, false);
                                }
                            } else if (!url.startsWith("#") && !url.startsWith("$")) {
                                g(url, characterStyle, dd6Var, false);
                            } else {
                                eVar.presentFragment(new bl5(url, this.b));
                            }
                        }
                    }
                } else if (characterStyle instanceof URLSpan) {
                    String url2 = ((URLSpan) characterStyle).getURL();
                    if (url2 != null) {
                        if (url2.startsWith("tel:")) {
                            l(dd6Var, characterStyle, url2.substring(4));
                        } else if (url2.matches("(?i)^(https?://)?(t\\.me|telegram\\.me|telegram\\.dog)/getpremium([/?#].*)?$")) {
                            Activity parentActivity = eVar.getParentActivity();
                            if (!url2.contains("://")) {
                                url2 = "https://".concat(url2);
                            }
                            v11.u(parentActivity, url2);
                        } else {
                            if (!z && (((characterStyle instanceof fic) && !url2.startsWith("mailto:")) || bm.G3(url2))) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!v11.A(url2)) {
                                z3 = z2;
                            }
                            g(url2, characterStyle, dd6Var, z3);
                        }
                    }
                } else if (characterStyle instanceof ClickableSpan) {
                    ((ClickableSpan) characterStyle).onClick(dd6Var);
                }
            }
        }
    }

    public final void g(String str, CharacterStyle characterStyle, dd6 dd6Var, boolean z) {
        owb owbVar;
        jt7 jt7Var = this.a;
        boolean z2 = true;
        if (!z && !bm.G3(str)) {
            v11.s(jt7Var.getParentActivity(), Uri.parse(str), true, true, d(dd6Var, characterStyle));
        } else {
            dk.o0(jt7Var, str, true, true, true, (!(characterStyle instanceof fic) || (owbVar = ((fic) characterStyle).a) == null || (owbVar.a & 1024) == 0) ? false : false, d(dd6Var, characterStyle), null, this.b);
        }
    }

    public final void h(g3a g3aVar, q06 q06Var, dd6 dd6Var, CharacterStyle characterStyle, SpannableString spannableString) {
        Layout layout;
        RectF rectF;
        StaticLayout staticLayout;
        ?? r13;
        StaticLayout build;
        g3aVar.e(q06Var);
        int u0 = vxb.u0(vxb.X5, this.b);
        if (characterStyle != null && (layout = dd6Var.getLayout()) != null && (layout.getText() instanceof Spanned)) {
            int spanStart = ((Spanned) layout.getText()).getSpanStart(characterStyle);
            int spanEnd = ((Spanned) layout.getText()).getSpanEnd(characterStyle);
            if (spanStart >= 0 && spanEnd > spanStart) {
                float totalPaddingLeft = dd6Var.getTotalPaddingLeft() - dd6Var.getScrollX();
                float totalPaddingTop = dd6Var.getTotalPaddingTop() - dd6Var.getScrollY();
                if (spannableString != null) {
                    int lineForOffset = layout.getLineForOffset(spanStart);
                    totalPaddingTop += layout.getLineTop(lineForOffset);
                    float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
                    float lineWidth = layout.getLineWidth(lineForOffset);
                    tc6 tc6Var = new tc6(true);
                    tc6Var.d(layout, spanStart, 0.0f);
                    layout.getSelectionPath(spanStart, spanEnd, tc6Var);
                    RectF rectF2 = new RectF();
                    tc6Var.computeBounds(rectF2, true);
                    StaticLayout k5 = xa7.k5(spannableString, layout.getPaint(), layout.getWidth(), 0.0f, false);
                    int length = spannableString.length();
                    float width = k5.getWidth();
                    float f = 0.0f;
                    for (int i = 0; i < k5.getLineCount(); i++) {
                        width = Math.min(width, k5.getLineLeft(i));
                        f = Math.max(f, k5.getLineRight(i));
                    }
                    totalPaddingLeft += Math.max(0.0f, Math.min(primaryHorizontal, lineWidth - Math.max(0.0f, f - width)));
                    rectF = rectF2;
                    spanEnd = length;
                    spanStart = 0;
                    staticLayout = k5;
                } else {
                    rectF = null;
                    staticLayout = layout;
                }
                Paint paint = new Paint(1);
                paint.setColor(u0);
                paint.setPathEffect(new CornerPathEffect(bm.M(5.0f)));
                ?? tc6Var2 = new tc6(true);
                tc6Var2.c = true;
                tc6Var2.d(staticLayout, spanStart, 0.0f);
                staticLayout.getSelectionPath(spanStart, spanEnd, tc6Var2);
                tc6Var2.a();
                RectF rectF3 = new RectF();
                tc6Var2.computeBounds(rectF3, true);
                TextPaint textPaint = new TextPaint(staticLayout.getPaint());
                textPaint.set(staticLayout.getPaint());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bn.cloneSpans(staticLayout.getText(), -1, textPaint.getFontMetricsInt()));
                if (spanStart > 0) {
                    r13 = 0;
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(0), 0, spanStart, 33);
                } else {
                    r13 = 0;
                }
                if (spanEnd < spannableStringBuilder.length()) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan((int) r13), spanEnd, spannableStringBuilder.length(), 33);
                }
                if (spannableString != null) {
                    build = xa7.k5(spannableStringBuilder, textPaint, staticLayout.getWidth(), 0.0f, r13);
                } else {
                    build = StaticLayout.Builder.obtain(spannableStringBuilder, r13, spannableStringBuilder.length(), textPaint, Math.max(1, staticLayout.getWidth())).setAlignment(staticLayout.getAlignment()).setLineSpacing(dd6Var.getLineSpacingExtra(), dd6Var.getLineSpacingMultiplier()).setIncludePad(dd6Var.getIncludeFontPadding()).setBreakStrategy(dd6Var.getBreakStrategy()).setHyphenationFrequency(dd6Var.getHyphenationFrequency()).build();
                }
                int[] iArr = new int[2];
                dd6Var.getLocationOnScreen(iArr);
                g3aVar.F = new e3a((tc6) tc6Var2, new int[]{iArr[0] + ((int) totalPaddingLeft), iArr[1] + ((int) totalPaddingTop)}, paint, build);
                int M = (int) ((bm.M(5.0f) / 2.0f) + iArr[0] + totalPaddingLeft + rectF3.left);
                int i2 = (int) (iArr[1] + totalPaddingTop + rectF3.top);
                g3aVar.F.setBounds(M, i2, ((int) rectF3.width()) + M, ((int) rectF3.height()) + i2);
                if (spannableString != null) {
                    float f2 = M;
                    Point point = bm.q;
                    if (rectF3.width() + f2 > point.x - bm.M(8.0f)) {
                        g3aVar.I -= (rectF3.width() + f2) - (point.x - bm.M(8.0f));
                    }
                    float f3 = i2;
                    if (rectF3.height() + f3 > ((point.y - bm.m) - bm.n) - bm.M(8.0f)) {
                        g3aVar.J -= (rectF3.height() + f3) - (((point.y - bm.m) - bm.n) - bm.M(8.0f));
                    }
                    if (rectF != null) {
                        g3aVar.K = rectF.width() / rectF3.width();
                        g3aVar.L = rectF.height() / rectF3.height();
                    }
                }
            }
        }
        this.a.showDialog(g3aVar);
    }

    public final void i(dd6 dd6Var, CharacterStyle characterStyle, String str) {
        hu1 d = d(dd6Var, characterStyle);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.a.getCurrentAccount());
        TLRPC.TL_payments_getBankCardData tL_payments_getBankCardData = new TLRPC.TL_payments_getBankCardData();
        tL_payments_getBankCardData.number = str;
        d.b = new rv2(connectionsManager, connectionsManager.sendRequest(tL_payments_getBankCardData, new ro0(this, d, dd6Var, str, characterStyle, (byte) 12), null, null, 0, a().u3, 1, true), (byte) 4);
        d.d();
    }

    public final void j(dd6 dd6Var, xa7 xa7Var, ArrayList arrayList, CharacterStyle characterStyle, TLRPC.TL_messageEntityFormattedDate tL_messageEntityFormattedDate) {
        ArrayList arrayList2;
        if (tL_messageEntityFormattedDate != null && xa7Var != null) {
            if (arrayList != null && !arrayList.isEmpty()) {
                arrayList2 = arrayList;
            } else {
                arrayList2 = new ArrayList(Collections.singletonList(xa7Var));
            }
            jt7 jt7Var = this.a;
            long e = wkc.h(jt7Var.getCurrentAccount()).e();
            String A = fi6.A(tL_messageEntityFormattedDate, System.currentTimeMillis(), Locale.getDefault(), true);
            q06 L = q06.L(jt7Var, dd6Var);
            g3a e2 = e(L);
            L.b(2131232113, fi6.M0(2131745974, null), new vt7(this, e2, A, (byte) 3), false);
            L.b(2131232087, fi6.M0(2131745975, null), new wf7((Object) this, (Object) L, (Object) xa7Var, A, (TLObject) tL_messageEntityFormattedDate, (Object) e2, (byte) 22), false);
            L.b(2131232272, fi6.M0(2131745973, null), new vn1(this, L, e, tL_messageEntityFormattedDate, arrayList2, e2, (byte) 3), false);
            SpannableString spannableString = new SpannableString(A);
            spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
            h(e2, L, dd6Var, characterStyle, spannableString);
        }
    }

    public final void k(dd6 dd6Var, xa7 xa7Var, ArrayList arrayList, CharacterStyle characterStyle, final String str) {
        cj7 cj7Var;
        boolean z;
        boolean z2;
        CharacterStyle characterStyle2;
        boolean z3;
        final cj7 cj7Var2;
        final Activity activity;
        jt7 jt7Var;
        int i;
        int i2;
        SpannableString spannableString;
        dd6 dd6Var2;
        yt7 yt7Var;
        SpannableString spannableString2;
        CharacterStyle characterStyle3;
        q06 q06Var;
        g3a g3aVar;
        SpannableString spannableString3;
        int i3;
        int i4;
        jt7 jt7Var2 = this.a;
        Activity parentActivity = jt7Var2.getParentActivity();
        cj7 cj7Var3 = new cj7(this, xa7Var, characterStyle, (byte) 17);
        q06 L = q06.L(jt7Var2, dd6Var);
        g3a e = e(L);
        boolean g = v11.g(Uri.parse(str), false, null);
        boolean T2 = a().T2(str);
        if (T2 && !g) {
            cj7Var = cj7Var3;
            z = true;
        } else {
            cj7Var = cj7Var3;
            z = false;
        }
        if (!str.startsWith("#") && !str.startsWith("$")) {
            z2 = false;
        } else {
            z2 = true;
        }
        boolean startsWith = str.startsWith("mailto:");
        if (!startsWith) {
            if (z && !z2) {
                i3 = 2131231933;
            } else {
                i3 = 2131232275;
            }
            if (z && !z2) {
                i4 = 2131747433;
            } else {
                i4 = 2131747459;
            }
            String M0 = fi6.M0(i4, null);
            boolean z4 = z2;
            characterStyle2 = characterStyle;
            jt7Var = jt7Var2;
            i = 2131232275;
            kf7 kf7Var = new kf7(this, z, z4, cj7Var, parentActivity, str, xa7Var, characterStyle2, dd6Var, arrayList);
            z3 = z;
            z2 = z4;
            cj7Var2 = cj7Var;
            activity = parentActivity;
            L.b(i3, M0, kf7Var, false);
        } else {
            characterStyle2 = characterStyle;
            z3 = z;
            cj7Var2 = cj7Var;
            activity = parentActivity;
            jt7Var = jt7Var2;
            i = 2131232275;
        }
        if ((z3 && !z2) || startsWith) {
            L.b(i, fi6.M0(2131747435, null), new Runnable(this) {
                public final yt7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            yt7 yt7Var2 = this.b;
                            boolean R2 = yt7Var2.a().R2(true);
                            cj7 cj7Var4 = cj7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (R2) {
                                cj7Var4.run();
                                v11.o(activity2, str2, false, null);
                                return;
                            }
                            dk.l0(activity2, yt7Var2.b, str2, true, new wv0((Object) yt7Var2, str2, (Object) cj7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            yt7 yt7Var3 = this.b;
                            boolean R22 = yt7Var3.a().R2(false);
                            cj7 cj7Var5 = cj7Var2;
                            String str3 = str;
                            if (R22) {
                                cj7Var5.run();
                                v11.p(str3);
                                return;
                            }
                            rxb rxbVar = yt7Var3.b;
                            Activity activity3 = activity;
                            dk.l0(activity3, rxbVar, str3, false, new p(yt7Var3, str3, cj7Var5, activity3));
                            return;
                    }
                }
            }, false);
        } else if (!startsWith && !z2 && !g && !T2) {
            L.b(2131231933, fi6.M0(2131747433, null), new Runnable(this) {
                public final yt7 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    switch (r5) {
                        case 0:
                            yt7 yt7Var2 = this.b;
                            boolean R2 = yt7Var2.a().R2(true);
                            cj7 cj7Var4 = cj7Var2;
                            Activity activity2 = activity;
                            String str2 = str;
                            if (R2) {
                                cj7Var4.run();
                                v11.o(activity2, str2, false, null);
                                return;
                            }
                            dk.l0(activity2, yt7Var2.b, str2, true, new wv0((Object) yt7Var2, str2, (Object) cj7Var4, (Object) activity2, (byte) 13));
                            return;
                        default:
                            yt7 yt7Var3 = this.b;
                            boolean R22 = yt7Var3.a().R2(false);
                            cj7 cj7Var5 = cj7Var2;
                            String str3 = str;
                            if (R22) {
                                cj7Var5.run();
                                v11.p(str3);
                                return;
                            }
                            rxb rxbVar = yt7Var3.b;
                            Activity activity3 = activity;
                            dk.l0(activity3, rxbVar, str3, false, new p(yt7Var3, str3, cj7Var5, activity3));
                            return;
                    }
                }
            }, false);
        }
        if (z2) {
            i2 = 2131751722;
        } else if (startsWith) {
            i2 = 2131751720;
        } else {
            i2 = 2131751721;
        }
        boolean z5 = z2;
        L.b(2131232113, fi6.M0(i2, null), new pb1(this, startsWith, str, z5, (byte) 4), false);
        if (T2 && !z5 && !startsWith && !str.startsWith("tg:") && (jt7Var.getFragmentView() instanceof FrameLayout)) {
            spannableString = null;
            L.b(2131232530, fi6.M0(2131742398, null), new tt7(this, str, (byte) 7), false);
        } else {
            spannableString = null;
        }
        if (startsWith) {
            spannableString3 = new SpannableString(str.substring(7));
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else if (characterStyle2 instanceof fic) {
            String d = v11.d(((fic) characterStyle2).getURL(), true);
            if (d.length() > 204) {
                d = d.substring(0, 204).concat("…");
            }
            spannableString3 = new SpannableString(d);
            spannableString3.setSpan(characterStyle2, 0, spannableString3.length(), 33);
        } else {
            dd6Var2 = dd6Var;
            yt7Var = this;
            spannableString2 = spannableString;
            characterStyle3 = characterStyle2;
            q06Var = L;
            g3aVar = e;
            yt7Var.h(g3aVar, q06Var, dd6Var2, characterStyle3, spannableString2);
        }
        dd6Var2 = dd6Var;
        yt7Var = this;
        characterStyle3 = characterStyle2;
        q06Var = L;
        g3aVar = e;
        spannableString2 = spannableString3;
        yt7Var.h(g3aVar, q06Var, dd6Var2, characterStyle3, spannableString2);
    }

    public final void l(dd6 dd6Var, CharacterStyle characterStyle, String str) {
        hu1 d = d(dd6Var, characterStyle);
        jt7 jt7Var = this.a;
        by2 r = by2.r(jt7Var.getCurrentAccount());
        TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) r.l0.get(sf8.i(str, false));
        qa5 qa5Var = new qa5(this, dd6Var, str, tL_contact, r, characterStyle, (byte) 4);
        if (tL_contact != null) {
            TLRPC.User X1 = a().X1(Long.valueOf(tL_contact.user_id));
            if (X1 != null) {
                qa5Var.a(X1);
                return;
            } else {
                jt7Var.getMessagesStorage().a.b(new cj7(this, tL_contact, qa5Var, (byte) 18));
                return;
            }
        }
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(jt7Var.getCurrentAccount());
        TLRPC.TL_contacts_resolvePhone tL_contacts_resolvePhone = new TLRPC.TL_contacts_resolvePhone();
        tL_contacts_resolvePhone.phone = sf8.i(str, false);
        d.b = new rv2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolvePhone, new uc5(this, d, qa5Var, (byte) 24)), (byte) 5);
        d.d();
    }

    public final void m(dd6 dd6Var, CharacterStyle characterStyle, String str) {
        c D = c.D(this.a.getCurrentAccount());
        boolean isValidAddress = WalletEngine2.isValidAddress(str);
        TLRPC.User[] userArr = new TLRPC.User[1];
        ufa ufaVar = new ufa(this, dd6Var, isValidAddress, str, userArr, characterStyle);
        if (isValidAddress) {
            hu1 d = d(dd6Var, characterStyle);
            boolean[] zArr = {false};
            if (d != null) {
                d.b = new wn1(zArr, (byte) 7);
                d.d();
            }
            D.m0(new xn1(this, zArr, d, userArr, ufaVar, (byte) 8), str);
            return;
        }
        ufaVar.run();
    }
}
