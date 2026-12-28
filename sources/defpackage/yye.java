package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public abstract class yye extends dz0 implements uv7 {
    public static final String[] Q1 = {"Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.45 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.110 Safari/537.36", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:94.0) Gecko/20100101 Firefox/94.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:95.0) Gecko/20100101 Firefox/95.0", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.93 Safari/537.36", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/96.0.4664.55 Safari/537.36"};
    public static HashMap R1;
    public final Drawable A1;
    public int B1;
    public int C1;
    public boolean D1;
    public boolean E1;
    public final sc8 F1;
    public final xye G1;
    public final che H1;
    public final nhe I1;
    public final View J1;
    public final TextView K1;
    public e L1;
    public e8f M1;
    public boolean N1;
    public final sn O1;
    public Boolean P1;
    public Integer k1;
    public final CharSequence l1;
    public final p5c m1;
    public final int n1;
    public final boolean o1;
    public final ylc p1;
    public final xr9 q1;
    public final xr9 r1;
    public final String s1;
    public String t1;
    public String u1;
    public final wye v1;
    public final u8 w1;
    public final am8 x1;
    public final kd6 y1;
    public final Drawable z1;

    public yye(Context context, String str, String str2, CharSequence charSequence, p5c p5cVar, int i, boolean z, ylc ylcVar) {
        super(1, (wie) null, context, false);
        String charSequence2;
        View view;
        this.D1 = aje.I.o();
        this.N1 = true;
        this.v0 = 0;
        D();
        this.l1 = charSequence;
        this.m1 = p5cVar;
        this.n1 = i;
        this.o1 = z;
        this.p1 = ylcVar;
        this.s1 = str;
        this.t1 = str2;
        sye syeVar = new sye(this, context);
        this.b = syeVar;
        this.O1 = new sn(320L, syeVar, h63.h);
        u8 u8Var = new u8(context);
        this.w1 = u8Var;
        u8Var.setPadding(nm.M(22.0f), nm.M(12.0f), nm.M(22.0f), nm.M(6.0f));
        u8Var.setTextSize(1, fna.S0);
        int i2 = aje.d5;
        cke.X(u8Var, i2, null);
        yje K = cke.K(0.2f, i2);
        cke.n(u8Var, 2, K.a, -1, 2, K.d, null);
        if (charSequence == null) {
            charSequence2 = "";
        } else {
            charSequence2 = charSequence.toString();
        }
        u8Var.setText(nz3.m(charSequence2, u8Var.getPaint().getFontMetricsInt(), true, null, 0));
        this.x1 = new am8(context, (byte) 25);
        kd6 kd6Var = new kd6(context, null);
        this.y1 = kd6Var;
        kd6Var.setDisablePaddingsOffsetY(true);
        kd6Var.setPadding(nm.M(22.0f), nm.M(12.0f), nm.M(22.0f), nm.M(6.0f));
        kd6Var.setTextSize(1, fna.S0);
        cke.X(kd6Var, i2, null);
        cke.G(kd6Var, aje.Rc, null);
        kd6Var.setTextIsSelectable(true);
        cke.C(kd6Var, aje.fg, null);
        int u0 = aje.u0(aje.gg, this.K0);
        this.C1 = u0;
        try {
            if (Build.VERSION.SDK_INT >= 29 && !v2i.b()) {
                Drawable textSelectHandleLeft = kd6Var.getTextSelectHandleLeft();
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                textSelectHandleLeft.setColorFilter(u0, mode);
                kd6Var.setTextSelectHandleLeft(textSelectHandleLeft);
                this.z1 = textSelectHandleLeft;
                Drawable textSelectHandleRight = kd6Var.getTextSelectHandleRight();
                textSelectHandleRight.setColorFilter(u0, mode);
                kd6Var.setTextSelectHandleRight(textSelectHandleRight);
                this.A1 = textSelectHandleRight;
            }
        } catch (Exception unused) {
        }
        this.x1.addView(this.y1, nqh.c(-1.0f, -1));
        if (this.p1 != null) {
            xr9 xr9Var = new xr9(this.a, null, context);
            this.q1 = xr9Var;
            xr9Var.setPadding(nm.M(22.0f), nm.M(12.0f), nm.M(22.0f), nm.M(6.0f));
            xr9Var.set(this.p1);
            xr9Var.setTranslationLoading(true);
            xr9 xr9Var2 = new xr9(this.a, null, context);
            this.r1 = xr9Var2;
            xr9Var2.setPadding(nm.M(22.0f), nm.M(12.0f), nm.M(22.0f), nm.M(6.0f));
        }
        sc8 sc8Var = new sc8((byte) 9, context, this);
        this.F1 = sc8Var;
        sc8Var.setOverScrollMode(1);
        sc8Var.setPadding(0, nm.M(56.0f) + nm.m, 0, nm.M(80.0f));
        sc8Var.setClipToPadding(true);
        tb6 tb6Var = new tb6();
        sc8Var.setLayoutManager(tb6Var);
        if (this.p1 != null) {
            view = this.q1;
        } else {
            view = this.w1;
        }
        ?? of9Var = new of9();
        of9Var.e = 1;
        of9Var.c = context;
        of9Var.d = view;
        this.G1 = of9Var;
        sc8Var.setAdapter(of9Var);
        sc8Var.setOnScrollListener(new hsa(this, (byte) 14));
        mye myeVar = new mye(this);
        myeVar.n(180L);
        myeVar.o(new LinearInterpolator());
        sc8Var.setItemAnimator(myeVar);
        this.b.addView(sc8Var, nqh.e(-1, -2, 80));
        che cheVar = new che();
        this.H1 = cheVar;
        cheVar.Q(sc8Var);
        cheVar.z0 = tb6Var;
        nhe m = cheVar.m(context);
        this.I1 = m;
        nm.F2(m);
        this.b.addView(m, nqh.e(-1, -1, 119));
        xr9 xr9Var3 = this.r1;
        if (xr9Var3 != null) {
            xr9Var3.setTextSelectionHelper(cheVar);
        }
        wye wyeVar = new wye(this, context);
        this.v1 = wyeVar;
        this.b.addView(wyeVar, nqh.e(-1, 78, 55));
        FrameLayout frameLayout = new FrameLayout(context);
        cke.h(aje.b5, null, frameLayout);
        View view2 = new View(context);
        this.J1 = view2;
        cke.h(aje.P5, null, view2);
        view2.setAlpha(0.0f);
        frameLayout.addView(view2, nqh.a(-1.0f, nm.i1() / nm.O(1.0f), 55));
        TextView textView = new TextView(context);
        this.K1 = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setGravity(17);
        cke.X(textView, aje.Bi, null);
        textView.setTypeface(nm.o());
        textView.setTextSize(1, 14.0f);
        textView.setText(ki6.M0(2131751960, null));
        int v0 = aje.v0(null, aje.xi, false);
        this.B1 = v0;
        textView.setBackground(sie.e(v0, 24.0f));
        textView.setOnClickListener(new kye(this, (byte) 0));
        frameLayout.addView(textView, nqh.d(-1, 48.0f, 87, 16.0f, 16.0f, 16.0f, 16.0f));
        this.b.addView(frameLayout, nqh.e(-1, -2, 87));
        P0();
    }

    public static SpannableStringBuilder A0(SpannableStringBuilder spannableStringBuilder) {
        if (spannableStringBuilder.length() <= 0) {
            return null;
        }
        spannableStringBuilder.replace(0, 1, (CharSequence) spannableStringBuilder.toString().substring(0, 1).toUpperCase());
        return spannableStringBuilder;
    }

    public static String B0(String str) {
        if (str != null && str.length() > 0) {
            return str.substring(0, 1).toUpperCase() + str.substring(1);
        }
        return null;
    }

    public static String D0() {
        return gj7.g1().getString("translate_to_language", ki6.D0().y.getLanguage());
    }

    public static HashMap E0(CharSequence charSequence) {
        HashMap hashMap = new HashMap();
        if (charSequence != null) {
            ArrayList j = nz3.j(charSequence, null);
            String charSequence2 = charSequence.toString();
            for (int i = 0; i < j.size(); i++) {
                lz3 lz3Var = (lz3) j.get(i);
                if (lz3Var != null && lz3Var.c != null) {
                    String substring = charSequence2.substring(lz3Var.a, lz3Var.b);
                    ArrayList arrayList = (ArrayList) hashMap.get(substring);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        hashMap.put(substring, arrayList);
                    }
                    arrayList.add(lz3Var);
                }
            }
        }
        return hashMap;
    }

    public static String G0(String str, boolean[] zArr, boolean[] zArr2) {
        hi6 hi6Var;
        String str2;
        if (str == null || str.equals("und") || str.equals("auto")) {
            return null;
        }
        String str3 = str.split("_")[0];
        if ("nb".equals(str3)) {
            str3 = "no";
        }
        if (zArr != null) {
            String N0 = ki6.N0("TranslateLanguage" + str3.toUpperCase());
            boolean startsWith = N0.startsWith("LOC_ERR");
            zArr[0] = startsWith ^ true;
            if (!startsWith) {
                return N0;
            }
        }
        if (zArr2 != null) {
            String N02 = ki6.N0("TranslateLanguageGenitive" + str3.toUpperCase());
            boolean startsWith2 = N02.startsWith("LOC_ERR");
            zArr2[0] = startsWith2 ^ true;
            if (!startsWith2) {
                return N02;
            }
        }
        String O0 = O0(str, false);
        if (O0 == null) {
            O0 = O0(str3, false);
        }
        if (O0 != null) {
            return O0;
        }
        if ("no".equals(str)) {
            str = "nb";
        }
        hi6 hi6Var2 = ki6.D0().B;
        Iterator it = ki6.D0().N.values().iterator();
        while (true) {
            if (it.hasNext()) {
                hi6Var = (hi6) it.next();
                String str4 = hi6Var.d;
                if (str4 != null && str4.equals("remote") && ((str2 = hi6Var.c) == null || !str2.endsWith("_raw"))) {
                    String str5 = hi6Var.f;
                    if (str5 != null && str5.equals(str)) {
                        break;
                    }
                }
            } else {
                hi6Var = null;
                break;
            }
        }
        if (hi6Var == null) {
            return null;
        }
        if (hi6Var2 != null && "en".equals(hi6Var2.f)) {
            return hi6Var.b;
        }
        return hi6Var.a;
    }

    public static String H0(String str) {
        String G0 = G0(str, null, null);
        if (G0 == null) {
            return null;
        }
        return G0.substring(0, 1).toUpperCase() + G0.substring(1);
    }

    public static TLRPC.TL_textWithEntities I0(TLRPC.TL_textWithEntities tL_textWithEntities, TLRPC.TL_textWithEntities tL_textWithEntities2) {
        lz3 lz3Var;
        ArrayList<TLRPC.MessageEntity> arrayList;
        if (tL_textWithEntities2 != null && tL_textWithEntities2.text != null) {
            for (int i = 0; i < tL_textWithEntities2.entities.size(); i++) {
                TLRPC.MessageEntity messageEntity = tL_textWithEntities2.entities.get(i);
                if (messageEntity instanceof TLRPC.TL_messageEntityTextUrl) {
                    if (messageEntity.url != null) {
                        String str = tL_textWithEntities2.text;
                        int i2 = messageEntity.offset;
                        String substring = str.substring(i2, messageEntity.length + i2);
                        if (TextUtils.equals(substring, messageEntity.url)) {
                            TLRPC.TL_messageEntityUrl tL_messageEntityUrl = new TLRPC.TL_messageEntityUrl();
                            tL_messageEntityUrl.offset = messageEntity.offset;
                            tL_messageEntityUrl.length = messageEntity.length;
                            tL_textWithEntities2.entities.set(i, tL_messageEntityUrl);
                        } else if (messageEntity.url.startsWith("https://t.me/") && substring.startsWith("@") && TextUtils.equals(substring.substring(1), messageEntity.url.substring(13))) {
                            TLRPC.TL_messageEntityMention tL_messageEntityMention = new TLRPC.TL_messageEntityMention();
                            tL_messageEntityMention.offset = messageEntity.offset;
                            tL_messageEntityMention.length = messageEntity.length;
                            tL_textWithEntities2.entities.set(i, tL_messageEntityMention);
                        }
                    }
                } else if ((messageEntity instanceof TLRPC.TL_messageEntityPre) && tL_textWithEntities != null && (arrayList = tL_textWithEntities.entities) != null && i < arrayList.size() && (tL_textWithEntities.entities.get(i) instanceof TLRPC.TL_messageEntityPre)) {
                    messageEntity.language = tL_textWithEntities.entities.get(i).language;
                }
            }
            if (tL_textWithEntities != null && tL_textWithEntities.text != null && !tL_textWithEntities.entities.isEmpty()) {
                HashMap E0 = E0(tL_textWithEntities.text);
                HashMap E02 = E0(tL_textWithEntities2.text);
                for (int i3 = 0; i3 < tL_textWithEntities.entities.size(); i3++) {
                    TLRPC.MessageEntity messageEntity2 = tL_textWithEntities.entities.get(i3);
                    if (messageEntity2 instanceof TLRPC.TL_messageEntityCustomEmoji) {
                        String str2 = tL_textWithEntities.text;
                        int i4 = messageEntity2.offset;
                        String substring2 = str2.substring(i4, messageEntity2.length + i4);
                        if (!TextUtils.isEmpty(substring2)) {
                            ArrayList arrayList2 = (ArrayList) E0.get(substring2);
                            ArrayList arrayList3 = (ArrayList) E02.get(substring2);
                            if (arrayList2 != null && arrayList3 != null) {
                                int i5 = 0;
                                while (true) {
                                    if (i5 < arrayList2.size()) {
                                        lz3 lz3Var2 = (lz3) arrayList2.get(i5);
                                        int i6 = lz3Var2.a;
                                        int i7 = messageEntity2.offset;
                                        if (i6 == i7 && lz3Var2.b == i7 + messageEntity2.length) {
                                            break;
                                        }
                                        i5++;
                                    } else {
                                        i5 = -1;
                                        break;
                                    }
                                }
                                if (i5 >= 0 && i5 < arrayList3.size() && (lz3Var = (lz3) arrayList3.get(i5)) != null) {
                                    int i8 = lz3Var.b;
                                    int i9 = lz3Var.a;
                                    int i10 = 0;
                                    while (true) {
                                        if (i10 < tL_textWithEntities2.entities.size()) {
                                            TLRPC.MessageEntity messageEntity3 = tL_textWithEntities2.entities.get(i10);
                                            if (messageEntity3 instanceof TLRPC.TL_messageEntityCustomEmoji) {
                                                int i11 = messageEntity3.offset;
                                                if (!nm.D1(i9, i8, i11, messageEntity3.length + i11)) {
                                                }
                                            }
                                            i10++;
                                        } else {
                                            TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji = new TLRPC.TL_messageEntityCustomEmoji();
                                            TLRPC.TL_messageEntityCustomEmoji tL_messageEntityCustomEmoji2 = (TLRPC.TL_messageEntityCustomEmoji) messageEntity2;
                                            tL_messageEntityCustomEmoji.document_id = tL_messageEntityCustomEmoji2.document_id;
                                            tL_messageEntityCustomEmoji.document = tL_messageEntityCustomEmoji2.document;
                                            tL_messageEntityCustomEmoji.offset = i9;
                                            tL_messageEntityCustomEmoji.length = i8 - i9;
                                            tL_textWithEntities2.entities.add(tL_messageEntityCustomEmoji);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return tL_textWithEntities2;
        }
        return null;
    }

    public static void L0(String str) {
        gj7.g1().edit().putString("translate_to_language", str).apply();
    }

    public static pye M0(Activity activity, yv1 yv1Var, p5c p5cVar, int i, boolean z, String str, String str2, CharSequence charSequence, boolean z2, qp1 qp1Var, Runnable runnable) {
        pye pyeVar = new pye(activity, str, str2, charSequence, p5cVar, i, z, runnable);
        pyeVar.K0(z2);
        pyeVar.L1 = yv1Var;
        pyeVar.M1 = qp1Var;
        if (yv1Var.getParentActivity() != null) {
            yv1Var.showDialog(pyeVar);
        }
        return pyeVar;
    }

    public static void N0(Context context, e eVar, String str, String str2, CharSequence charSequence, x22 x22Var, ghb ghbVar) {
        if (context == null) {
            return;
        }
        rye ryeVar = new rye(context, str, str2, charSequence, ghbVar);
        ryeVar.K0(false);
        ryeVar.L1 = eVar;
        ryeVar.M1 = x22Var;
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(ryeVar);
                return;
            }
            return;
        }
        ryeVar.show();
    }

    public static String O0(String str, boolean z) {
        Locale locale;
        Locale locale2;
        if (str != null) {
            if (R1 == null) {
                R1 = new HashMap();
                try {
                    Locale[] availableLocales = Locale.getAvailableLocales();
                    for (int i = 0; i < availableLocales.length; i++) {
                        R1.put(availableLocales[i].getLanguage(), availableLocales[i]);
                        String country = availableLocales[i].getCountry();
                        if (country != null && country.length() > 0) {
                            HashMap hashMap = R1;
                            hashMap.put(availableLocales[i].getLanguage() + "-" + country.toLowerCase(), availableLocales[i]);
                        }
                    }
                } catch (Exception unused) {
                }
            }
            String lowerCase = str.replace("_", "-").toLowerCase();
            try {
                Locale locale3 = (Locale) R1.get(lowerCase);
                if (locale3 != null) {
                    if (z) {
                        locale = locale3;
                    } else {
                        locale = Locale.getDefault();
                    }
                    String displayLanguage = locale3.getDisplayLanguage(locale);
                    if (lowerCase.contains("-")) {
                        if (z) {
                            locale2 = locale3;
                        } else {
                            locale2 = Locale.getDefault();
                        }
                        String displayCountry = locale3.getDisplayCountry(locale2);
                        if (!TextUtils.isEmpty(displayCountry)) {
                            return displayLanguage + " (" + displayCountry + ")";
                        }
                        return displayLanguage;
                    }
                    return displayLanguage;
                }
                return null;
            } catch (Exception unused2) {
                return null;
            }
        }
        return null;
    }

    public static void z0(String str, String str2, String str3, w7f w7fVar) {
        if (str2 == null) {
            eqh.b(str, new lye(w7fVar, str, str3), new lye(w7fVar, str, str3), false);
            return;
        }
        String encode = Uri.encode(str);
        if (encode.length() > 5000) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i < encode.length()) {
                int min = Math.min(i + 5000, encode.length());
                int i2 = min - 1;
                int lastIndexOf = encode.lastIndexOf("%0A", i2);
                if (lastIndexOf < i) {
                    lastIndexOf = -1;
                }
                if (lastIndexOf == -1) {
                    int lastIndexOf2 = encode.lastIndexOf("%20", i2);
                    if (lastIndexOf2 >= i) {
                        lastIndexOf = lastIndexOf2;
                    } else {
                        lastIndexOf = -1;
                    }
                }
                if (lastIndexOf != -1) {
                    min = lastIndexOf + 3;
                }
                arrayList.add(encode.substring(i, min));
                i = min;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                arrayList2.add(null);
            }
            boolean[] zArr = new boolean[1];
            int i4 = 0;
            while (i4 < arrayList.size()) {
                w7f w7fVar2 = w7fVar;
                new oye(str2, str3, (String) arrayList.get(i4), new e(zArr, arrayList2, i4, w7fVar2, (byte) 10)).start();
                i4++;
                w7fVar = w7fVar2;
            }
            return;
        }
        new oye(str2, str3, encode, w7fVar).start();
    }

    @Override
    public final void C() {
        if (this.k1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k1.intValue(), true);
            this.k1 = null;
        }
        super.C();
    }

    public final float C0(boolean z) {
        sn snVar;
        sc8 sc8Var = this.F1;
        float top = sc8Var.getTop();
        if (sc8Var.getChildCount() >= 1) {
            top += Math.max(0, sc8Var.getChildAt(sc8Var.getChildCount() - 1).getTop());
        }
        float max = Math.max(0.0f, top - nm.M(78.0f));
        if (z && (snVar = this.O1) != null) {
            if (!sc8Var.M1 && !this.E1) {
                return snVar.f(false, max);
            }
            snVar.f(true, max);
        }
        return max;
    }

    public final boolean F0() {
        sc8 sc8Var;
        View childAt;
        float f = 0.0f;
        int i = 0;
        while (true) {
            sc8Var = this.F1;
            if (i >= sc8Var.getChildCount()) {
                break;
            }
            if (RecyclerView.U(sc8Var.getChildAt(i)) == 1) {
                f += childAt.getHeight();
            }
            i++;
        }
        if (f < (sc8Var.getHeight() - sc8Var.getPaddingTop()) - sc8Var.getPaddingBottom()) {
            return false;
        }
        return true;
    }

    public final CharSequence J0(CharSequence charSequence) {
        URLSpan[] uRLSpanArr;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        if (this.M1 != null || this.L1 != null) {
            for (URLSpan uRLSpan : (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class)) {
                int spanStart = spannableStringBuilder.getSpanStart(uRLSpan);
                int spanEnd = spannableStringBuilder.getSpanEnd(uRLSpan);
                if (spanStart != -1 && spanEnd != -1) {
                    spannableStringBuilder.removeSpan(uRLSpan);
                    spannableStringBuilder.setSpan(new q1(this, uRLSpan, (byte) 9), spanStart, spanEnd, 33);
                }
            }
        }
        return nz3.m(spannableStringBuilder, this.y1.getPaint().getFontMetricsInt(), true, null, 0);
    }

    public final void K0(boolean z) {
        kd6 kd6Var = this.y1;
        if (kd6Var != null) {
            kd6Var.setTextIsSelectable(!z);
        }
        if (z) {
            getWindow().addFlags(8192);
            nm.j2();
            return;
        }
        getWindow().clearFlags(8192);
        nm.j2();
    }

    public final void P0() {
        String charSequence;
        if (this.k1 != null) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.k1.intValue(), true);
            this.k1 = null;
        }
        if ("alternative".equalsIgnoreCase((String) gj7.w1(this.a).r4.Z2.g)) {
            Q0();
            return;
        }
        String str = this.t1;
        if (str != null) {
            str = str.split("_")[0];
        }
        if ("nb".equals(str)) {
            str = "no";
        }
        if (this.p1 != null && this.m1 != null) {
            b4e b4eVar = new b4e();
            b4eVar.flags |= 1;
            b4eVar.peer = this.m1;
            b4eVar.id.add(Integer.valueOf(this.n1));
            b4eVar.to_lang = i0f.F(str);
            this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(b4eVar, new kpa(this, (byte) 15)));
            return;
        }
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        CharSequence charSequence2 = this.l1;
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        tL_textWithEntities.text = charSequence;
        if (this.o1 && this.m1 != null) {
            ?? tLMethod = new TLMethod();
            tLMethod.peer = this.m1;
            tLMethod.id = this.n1;
            tLMethod.to_lang = i0f.F(str);
            this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequestTyped(tLMethod, new lc((byte) 0), new yf7(this, tL_textWithEntities, (byte) 18)));
            return;
        }
        c4e c4eVar = new c4e();
        p5c p5cVar = this.m1;
        int i = c4eVar.flags;
        if (p5cVar != null) {
            c4eVar.flags = i | 1;
            c4eVar.peer = p5cVar;
            c4eVar.id.add(Integer.valueOf(this.n1));
        } else {
            c4eVar.flags = i | 2;
            c4eVar.text.add(tL_textWithEntities);
        }
        c4eVar.to_lang = i0f.F(str);
        this.k1 = Integer.valueOf(ConnectionsManager.getInstance(this.a).sendRequest(c4eVar, new ata(this, tL_textWithEntities, (byte) 22)));
    }

    public final void Q0() {
        String charSequence;
        CharSequence charSequence2 = this.l1;
        if (charSequence2 == null) {
            charSequence = "";
        } else {
            charSequence = charSequence2.toString();
        }
        String str = this.s1;
        if (str != null) {
            str = str.split("_")[0];
        }
        String str2 = "no";
        if ("nb".equals(str)) {
            str = "no";
        }
        String str3 = this.t1;
        if (str3 != null) {
            str3 = str3.split("_")[0];
        }
        if (!"nb".equals(str3)) {
            str2 = str3;
        }
        z0(charSequence, str, str2, new o7b(this, (byte) 10));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.r4) {
            this.w1.invalidate();
            this.y1.invalidate();
        }
    }

    @Override
    public void dismiss() {
        super.dismiss();
        yv7.e().n(this, yv7.r4);
        yv7.e().n(this, yv7.R5);
        yv7.e().n(this, yv7.Q5);
    }

    @Override
    public final void m0() {
        try {
            super.m0();
            int v0 = aje.v0(null, aje.xi, false);
            TextView textView = this.K1;
            if (textView != null && (v0 != this.B1 || this.D1 != aje.I.o())) {
                this.B1 = v0;
                this.D1 = aje.I.o();
                textView.setBackground(sie.e(v0, 24.0f));
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        try {
            int u0 = aje.u0(aje.gg, this.K0);
            if (u0 != this.C1) {
                this.C1 = u0;
                Drawable drawable = this.z1;
                if (drawable != null) {
                    drawable.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
                }
                Drawable drawable2 = this.A1;
                if (drawable2 != null) {
                    drawable2.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
                }
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override
    public final void show() {
        super.show();
        yv7.e().b(this, yv7.r4);
        yv7.e().b(this, yv7.R5);
        yv7.e().b(this, yv7.Q5);
    }

    @Override
    public final boolean z() {
        return false;
    }
}
