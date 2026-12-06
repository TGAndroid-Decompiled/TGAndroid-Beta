package defpackage;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Parcelable;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.widget.FrameLayout;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class yt implements mkc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public yt(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override
    public final void a(Object obj) {
        Uri uri;
        String str;
        Intent intent;
        String country;
        BufferedReader bufferedReader;
        boolean z;
        Object[] objArr;
        int M;
        int M2;
        int i;
        int i2;
        ArrayList<TLRPC.Document> arrayList;
        TLRPC.ChatFull N0;
        TLRPC.User X1;
        TLRPC.Document document;
        String str2 = null;
        TLObject tLObject = null;
        boolean z2 = true;
        Object[] objArr2 = null;
        boolean z3 = false;
        int i3 = 0;
        switch (this.a) {
            case 0:
                o oVar = (o) this.b;
                m mVar = (m) this.c;
                Activity activity = (Activity) this.d;
                String str3 = (String) obj;
                if (!TextUtils.isEmpty(str3) && mVar.getWebView() != null) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3.trim());
                    ul.c(spannableStringBuilder, 1, false, true);
                    URLSpan[] uRLSpanArr = (URLSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), URLSpan.class);
                    int length = spannableStringBuilder.length();
                    int i4 = 0;
                    for (int i5 = 0; i5 < uRLSpanArr.length; i5++) {
                        length = Math.min(spannableStringBuilder.getSpanStart(uRLSpanArr[i5]), length);
                        i4 = Math.max(spannableStringBuilder.getSpanEnd(uRLSpanArr[i5]), i4);
                    }
                    oVar.i0.k(false);
                    Pattern pattern = Utilities.a;
                    try {
                        uri = Uri.parse(str3);
                    } catch (Exception unused) {
                        uri = null;
                    }
                    if ((uRLSpanArr.length > 0 && length == 0 && i4 > 0) || (uri != null && uri.getScheme() != null)) {
                        if (uri != null && uri.getScheme() == null && uri.getHost() == null && uri.getPath() != null) {
                            str3 = q11.x(uri, "https", null, uri.getEncodedPath(), "/");
                        }
                        mVar.getWebView().loadUrl(str3);
                        return;
                    }
                    hb.b(activity, str3);
                    qw0 webView = mVar.getWebView();
                    String str4 = d3a.a().b;
                    if (str4 != null) {
                        str2 = str4 + URLEncoder.encode(str3);
                    }
                    webView.loadUrl(str2);
                    return;
                }
                return;
            case 1:
                o oVar2 = (o) this.b;
                String str5 = (String) this.c;
                String str6 = (String) this.d;
                Boolean bool = (Boolean) obj;
                qh7.s1(oVar2.Y).m(str5, true);
                if (!TextUtils.isEmpty(str6) && !TextUtils.equals(str6, str5)) {
                    qh7.s1(oVar2.Y).m(str6, true);
                }
                if (!bool.booleanValue()) {
                    oVar2.a0();
                    return;
                } else {
                    LaunchActivity.J1 = new qt(oVar2, (byte) 5);
                    return;
                }
            case 2:
                yz yzVar = (yz) this.b;
                ((boolean[]) this.c)[0] = false;
                new p5(yzVar.getContext(), (nvb) this.d, yzVar.c2, (List) obj).show();
                return;
            case 3:
                j00 j00Var = (j00) this.b;
                nvb nvbVar = (nvb) this.d;
                List list = (List) obj;
                ((boolean[]) this.c)[0] = false;
                if (j00Var.d2 != null) {
                    new p5(j00Var.getContext(), nvbVar, j00Var.d2, list).show();
                    j00Var.dismiss();
                    return;
                }
                return;
            case 4:
                l30 l30Var = (l30) this.b;
                wd wdVar = (wd) this.c;
                TLRPC.Document document2 = (TLRPC.Document) this.d;
                TLRPC.InputFile inputFile = (TLRPC.InputFile) obj;
                if (inputFile == null) {
                    wdVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_uploadMedia tL_messages_uploadMedia = new TLRPC.TL_messages_uploadMedia();
                tL_messages_uploadMedia.peer = qh7.s1(l30Var.a).j1(uic.h(l30Var.a).e());
                TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument = new TLRPC.TL_inputMediaUploadedDocument();
                tL_messages_uploadMedia.media = tL_inputMediaUploadedDocument;
                tL_inputMediaUploadedDocument.file = inputFile;
                tL_inputMediaUploadedDocument.mime_type = document2.mime_type;
                tL_inputMediaUploadedDocument.attributes.addAll(document2.attributes);
                ConnectionsManager.getInstance(l30Var.a).sendRequest(tL_messages_uploadMedia, new dm(l30Var, wdVar, (byte) 1));
                return;
            case 5:
                uw0 uw0Var = (uw0) this.b;
                String str7 = (String) this.c;
                sw0 sw0Var = (sw0) this.d;
                Boolean bool2 = (Boolean) obj;
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (bool2.booleanValue()) {
                        if (TextUtils.isEmpty(str7)) {
                            str = "removed";
                        } else {
                            str = "updated";
                        }
                    } else {
                        str = "failed";
                    }
                    jSONObject.put("status", str);
                    uw0Var.u(sw0Var, "biometry_token_updated", jSONObject);
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 6:
                di1 di1Var = (di1) this.b;
                mkc mkcVar = (mkc) this.d;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts = (TL_stories.TL_premium_myBoosts) obj;
                if (((TL_stories.TL_premium_boostsStatus) this.c).next_level_boosts > 0) {
                    z2 = false;
                }
                di1Var.m = z2;
                di1Var.a(tL_premium_myBoosts);
                mkcVar.a(di1Var);
                return;
            case 7:
                gw1 gw1Var = (gw1) this.b;
                f97 f97Var = (f97) this.c;
                k97 k97Var = (k97) this.d;
                Long l = (Long) obj;
                if (f97Var != null) {
                    ArrayList arrayList2 = f97Var.d;
                    for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                        if (!gw1Var.getSendMessagesHelper().j0(l.longValue(), (k97) arrayList2.get(i6), false)) {
                            z2 = false;
                        }
                    }
                    if (z2 && gw1Var.g4 == 0) {
                        gw1Var.da(false);
                        return;
                    }
                    return;
                } else if (gw1Var.getSendMessagesHelper().j0(l.longValue(), k97Var, false)) {
                    gw1Var.Id(false);
                    if (gw1Var.g4 == 0) {
                        gw1Var.da(false);
                        return;
                    }
                    return;
                } else {
                    return;
                }
            case 8:
                gw1 gw1Var2 = (gw1) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                String str8 = (String) this.d;
                Boolean bool3 = (Boolean) obj;
                if (gw1Var2.getParentActivity() != null) {
                    if (bool3.booleanValue()) {
                        intent = new Intent("android.intent.action.INSERT");
                        intent.setType("vnd.android.cursor.dir/raw_contact");
                    } else {
                        intent = new Intent("android.intent.action.INSERT_OR_EDIT");
                        intent.setType("vnd.android.cursor.item/contact");
                    }
                    Intent intent2 = intent;
                    if (user != null) {
                        intent2.putExtra("name", nx2.m(0, user.first_name, user.last_name));
                    }
                    ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("mimetype", "vnd.android.cursor.item/phone_v2");
                    if (!str8.startsWith("+")) {
                        TLRPC.User f = gw1Var2.getUserConfig().f();
                        HashMap hashMap = new HashMap();
                        try {
                            bufferedReader = new BufferedReader(new InputStreamReader(a.b.getResources().getAssets().open("countries.txt")));
                        } catch (Exception e2) {
                            if4.g(e2, true);
                        }
                        while (true) {
                            String readLine = bufferedReader.readLine();
                            if (readLine != null) {
                                String[] split = readLine.split(";");
                                ?? obj2 = new Object();
                                obj2.a = split[2];
                                String str9 = split[0];
                                obj2.c = str9;
                                obj2.d = split[1];
                                List list2 = (List) hashMap.get(str9);
                                if (list2 == null) {
                                    String str10 = split[0];
                                    ArrayList arrayList4 = new ArrayList();
                                    hashMap.put(str10, arrayList4);
                                    list2 = arrayList4;
                                }
                                list2.add(obj2);
                            } else {
                                bufferedReader.close();
                                String str11 = f.phone;
                                int i7 = 4;
                                while (true) {
                                    if (i7 >= 1) {
                                        List list3 = (List) hashMap.get(str11.substring(0, i7));
                                        if (list3 != null && list3.size() > 0) {
                                            String str12 = ((i03) list3.get(0)).c;
                                            if (str12.endsWith("0") && str8.startsWith("0")) {
                                                str8 = str8.substring(1);
                                            }
                                            str8 = xg4.y("+", str12, str8);
                                            objArr2 = 1;
                                        } else {
                                            i7--;
                                        }
                                    }
                                }
                                if (objArr2 == null) {
                                    Context context = a.b;
                                    if (context != null) {
                                        country = ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getSimCountryIso().toUpperCase(Locale.US);
                                    } else {
                                        country = Locale.getDefault().getCountry();
                                    }
                                    if (country.endsWith("0") && str8.startsWith("0")) {
                                        str8 = str8.substring(1);
                                    }
                                    str8 = xg4.y("+", country, str8);
                                }
                            }
                        }
                    }
                    contentValues.put("data1", str8);
                    contentValues.put("data2", (Integer) 2);
                    arrayList3.add(contentValues);
                    intent2.putExtra("finishActivityOnSaveCompleted", true);
                    intent2.putParcelableArrayListExtra("data", arrayList3);
                    gw1Var2.getParentActivity().startActivity(intent2);
                    return;
                }
                return;
            case 9:
                Boolean bool4 = (Boolean) obj;
                ((gw1) this.b).j9((TLRPC.TL_attachMenuBot) this.d, (TLRPC.User) this.c);
                return;
            case 10:
                qv1 qv1Var = (qv1) this.b;
                qd2 qd2Var = (qd2) this.d;
                TL_account.contentSettings contentsettings = (TL_account.contentSettings) obj;
                ((wd) this.c).d(200L);
                if (qv1Var.a.getMessagesController().n4.l.f && !TextUtils.isEmpty(qv1Var.a.getMessagesController().n4.a3.f)) {
                    z = true;
                } else {
                    z = false;
                }
                if ((contentsettings == null || !contentsettings.sensitive_can_change) && z) {
                    objArr = 1;
                } else {
                    objArr = null;
                }
                boolean[] zArr = new boolean[1];
                FrameLayout frameLayout = new FrameLayout(qv1Var.a.getParentActivity());
                if (z) {
                    zArr[0] = true;
                } else if (contentsettings != null && contentsettings.sensitive_can_change) {
                    ni2 ni2Var = new ni2(1, qv1Var.a.getResourceProvider(), qv1Var.a.getParentActivity());
                    ni2Var.setBackground(svb.M0(false));
                    ni2Var.e(fg6.M0(2131748226, null), "", zArr[0], false, false);
                    if (fg6.a0) {
                        M = ul.M(16.0f);
                    } else {
                        M = ul.M(8.0f);
                    }
                    if (fg6.a0) {
                        M2 = ul.M(8.0f);
                    } else {
                        M2 = ul.M(16.0f);
                    }
                    ni2Var.setPadding(M, 0, M2, 0);
                    frameLayout.addView(ni2Var, n0f.d(-1, 48.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
                    ni2Var.setOnClickListener(new re(zArr, (byte) 9));
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qv1Var.a.getResourceProvider(), qv1Var.a.getParentActivity());
                alertDialog$Builder.a.S = fg6.M0(2131748217, null);
                if (objArr != null) {
                    i = 2131748219;
                } else {
                    i = 2131748220;
                }
                alertDialog$Builder.a.U = fg6.M0(i, null);
                alertDialog$Builder.n(frameLayout);
                alertDialog$Builder.a.H = (byte) 9;
                if (objArr != null) {
                    i2 = 2131748218;
                } else {
                    i2 = 2131752563;
                }
                alertDialog$Builder.g(fg6.M0(i2, null), null);
                if (objArr == null) {
                    alertDialog$Builder.j(fg6.M0(2131748225, null), new gg(qv1Var, qd2Var, zArr, z, contentsettings));
                }
                qv1Var.a.showDialog(alertDialog$Builder.a);
                return;
            case 11:
                qv1 qv1Var2 = (qv1) this.b;
                k97 k97Var2 = (k97) this.c;
                av1 av1Var = (av1) this.d;
                if (((Boolean) obj).booleanValue()) {
                    gw1 gw1Var3 = qv1Var2.a;
                    int D0 = k97Var2.D0();
                    TLRPC.MessageMedia o1 = k97.o1(k97Var2.k);
                    if (o1 instanceof TLRPC.TL_messageMediaDice) {
                        TLRPC.TL_messages_emojiGameOutcome tL_messages_emojiGameOutcome = ((TLRPC.TL_messageMediaDice) o1).game_outcome;
                    }
                    y0 y0Var = new y0(qv1Var2, k97Var2, (byte) 25);
                    int i8 = gya.U1;
                    TLRPC.EmojiGameInfo emojiGameInfo = qh7.s1(gw1Var3.getCurrentAccount()).q5;
                    if (emojiGameInfo instanceof TLRPC.TL_emojiGameDiceInfo) {
                        long j = ((TLRPC.TL_emojiGameDiceInfo) emojiGameInfo).prev_stake;
                        g31 g31Var = new g31(gw1Var3.getContext(), gw1Var3.getResourceProvider());
                        g31Var.a.setScaleX(1.25f);
                        g31Var.a.setScaleY(1.25f);
                        if (D0 == 1) {
                            g31Var.a.setImageResource(2131231061);
                        } else if (D0 == 2) {
                            g31Var.a.setImageResource(2131231062);
                        } else {
                            g99 g99Var = g31Var.a;
                            if (D0 == 3) {
                                g99Var.setImageResource(2131231063);
                            } else if (D0 == 4) {
                                g99Var.setImageResource(2131231064);
                            } else if (D0 == 5) {
                                g99Var.setImageResource(2131231065);
                            } else if (D0 == 6) {
                                g99Var.setImageResource(2131231066);
                            } else {
                                g99Var.setScaleX(0.8f);
                                g31Var.a.setScaleY(0.8f);
                                g31Var.a.setImageDrawable(yx3.f("🎲"));
                            }
                        }
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(fg6.M0(2131744835, null));
                        spannableStringBuilder2.append((CharSequence) c7b.K0(j));
                        spannableStringBuilder2.append((CharSequence) "  ").append((CharSequence) d61.b(fg6.M0(2131744833, null), new b4a(gw1Var3, y0Var, (byte) 27), gw1Var3.getResourceProvider(), null));
                        ul.D2(g31Var.b);
                        c61 c61Var = new c61(gw1Var3.getContext());
                        g31Var.b = c61Var;
                        c61Var.setSingleLine();
                        g31Var.b.setTypeface(Typeface.SANS_SERIF);
                        g31Var.b.setTextSize(1, 15.0f);
                        g31Var.b.setEllipsize(TextUtils.TruncateAt.END);
                        g31Var.b.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
                        g31Var.addView(g31Var.b, n0f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
                        g31Var.b.setText(c7b.S0(spannableStringBuilder2, 0.9f, 0.0f, 1.0f));
                        qwb.G(g31Var.b, svb.vj, gw1Var3.getResourceProvider());
                        g31Var.setTextColor(svb.w0(svb.wj, gw1Var3.getResourceProvider()));
                        g31Var.b.setSingleLine(false);
                        g31Var.b.setMaxLines(2);
                        x31 x31Var = new x31(gw1Var3.getResourceProvider(), gw1Var3.getContext(), true);
                        x31Var.e(fg6.M0(2131744834, null));
                        x31Var.b = new dya(y0Var, j, (byte) 0);
                        g31Var.setButton(x31Var);
                        h41.b0(gw1Var3).b(g31Var, 2750).j();
                        return;
                    }
                    return;
                }
                av1Var.run();
                return;
            case 12:
                t82 t82Var = (t82) this.b;
                gw1 gw1Var4 = (gw1) this.c;
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = (TLRPC.TL_messageMediaToDo) this.d;
                Long l2 = (Long) obj;
                if (gw1Var4.W7()) {
                    xj.J(gw1Var4.getParentActivity(), gw1Var4.a(), new we(t82Var, tL_messageMediaToDo, l2, (byte) 24));
                    return;
                }
                t82Var.v0.c(tL_messageMediaToDo, null, null, null, true, 0, l2.longValue());
                t82Var.d.W(true);
                return;
            case 13:
                Boolean bool5 = (Boolean) obj;
                ((xl3) this.b).c4((TLRPC.TL_attachMenuBot) this.c, (LaunchActivity) this.d);
                return;
            case 14:
                xl3 xl3Var = (xl3) this.b;
                Long l3 = (Long) this.d;
                Runnable runnable = (Runnable) obj;
                ((wd) this.c).t(150L);
                Boolean bool6 = xl3Var.H.bot_participant;
                if (bool6 != null && bool6.booleanValue()) {
                    xl3Var.getMessagesController().k(l3.longValue(), xl3Var.getMessagesController().X1(Long.valueOf(xl3Var.I)), null, xl3Var, false, runnable, new he(runnable, (byte) 11));
                    return;
                } else {
                    runnable.run();
                    return;
                }
            case 15:
                v34 v34Var = (v34) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                Runnable runnable2 = (Runnable) this.d;
                ArrayList arrayList6 = (ArrayList) obj;
                int size = arrayList6.size();
                while (i3 < size) {
                    Object obj3 = arrayList6.get(i3);
                    i3++;
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) obj3;
                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                        arrayList = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                        TLRPC.TL_messages_stickerSet m0 = yw6.d0(v34Var.a.G.d1).m0(yw6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                        if (m0 != null) {
                            arrayList = m0.documents;
                        } else {
                            arrayList = null;
                        }
                    } else {
                        arrayList = stickerSetCovered.covers;
                    }
                    if (arrayList != null && !arrayList.isEmpty()) {
                        arrayList5.add(new p34(stickerSetCovered, arrayList));
                    }
                }
                runnable2.run();
                return;
            case 16:
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) obj;
                ((ua4) this.b).b.put(((ta4) this.c).b, tL_factCheck);
                ((k97) this.d).k.factcheck = tL_factCheck;
                return;
            case 17:
                Utilities.d.b(new jp1((eg4) this.b, (String) this.c, (String) this.d, (hdb) obj, (byte) 19));
                return;
            case 18:
                c cVar = (c) this.b;
                fkc fkcVar = (fkc) this.c;
                String str13 = (String) this.d;
                byte[] bArr = (byte[]) obj;
                if (bArr == null) {
                    fkcVar.a(null, null);
                    return;
                }
                TL_wallet.walletUserAddress walletuseraddress = new TL_wallet.walletUserAddress();
                walletuseraddress.user_id = 0L;
                walletuseraddress.address = str13;
                walletuseraddress.public_key = bArr;
                cVar.P.put(str13, walletuseraddress);
                fkcVar.a(walletuseraddress, null);
                return;
            case 19:
                c cVar2 = (c) this.b;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                cVar2.q.put(wallettransaction, (mkc) this.c);
                cVar2.r.put(wallettransaction, (Runnable) this.d);
                return;
            case 20:
                o75 o75Var = (o75) this.b;
                TL_wallet.walletStakingInfo walletstakinginfo = (TL_wallet.walletStakingInfo) this.c;
                c cVar3 = (c) this.d;
                if (((Boolean) obj).booleanValue()) {
                    o75Var.h(walletstakinginfo);
                } else {
                    o75Var.m();
                    o75Var.g(true);
                }
                cVar3.M();
                return;
            case 21:
                h95 h95Var = (h95) this.b;
                h95Var.getClass();
                ul.e3(new jp1(h95Var, (TL_wallet.tonConnectSession) this.c, (String) obj, (f82) this.d, (byte) 27));
                return;
            case 22:
                h95 h95Var2 = (h95) this.b;
                d95 d95Var = (d95) this.c;
                d92 d92Var = (d92) this.d;
                String str14 = (String) obj;
                h95Var2.getClass();
                d95Var.p = (d95Var.n || h95Var2.i(d95Var) || !h95Var2.A(d95Var) || str14 != null) ? false : false;
                d92Var.a(null, str14);
                return;
            case 23:
                h95 h95Var3 = (h95) this.b;
                d95 d95Var2 = (d95) this.c;
                mkc mkcVar2 = (mkc) this.d;
                String str15 = (String) obj;
                d95Var2.m = false;
                if (d95Var2.r == null && h95Var3.g == d95Var2) {
                    h95Var3.g = null;
                }
                mkcVar2.a(str15);
                return;
            case 24:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                p11 p11Var = (p11) this.c;
                int[] iArr = (int[]) this.d;
                Long l4 = (Long) obj;
                String str16 = LaunchActivity.C1;
                if (p11Var != null) {
                    p11Var.b();
                }
                if (l4 != null) {
                    tLObject = qh7.s1(launchActivity.P).b2(l4.longValue());
                }
                if (tLObject == null) {
                    e Q = LaunchActivity.Q();
                    if (Q != null && (Q instanceof gw1)) {
                        ((gw1) Q).Rb();
                        return;
                    }
                    return;
                }
                new w15(launchActivity, iArr[0], l4.longValue(), null, null).show();
                return;
            case 25:
                z86 z86Var = (z86) this.b;
                TL_stories.TL_premium_myBoosts tL_premium_myBoosts2 = (TL_stories.TL_premium_myBoosts) this.d;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                ((af6) this.c).setLoading(false);
                if (tL_premium_boostsStatus != null) {
                    z86Var.S1.boosts++;
                    if (z86Var.Y1 == 32 && (N0 = qh7.s1(z86Var.a).N0(-z86Var.R1)) != null) {
                        N0.boosts_applied++;
                    }
                    z86Var.f1();
                    z86Var.l1(tL_premium_boostsStatus, z86Var.V1);
                    di1 di1Var2 = z86Var.T1;
                    if (z86Var.S1.next_level_boosts <= 0) {
                        z3 = true;
                    }
                    di1Var2.m = z3;
                    di1Var2.l = true;
                    di1Var2.a(tL_premium_myBoosts2);
                    z86Var.h1();
                    return;
                }
                return;
            case 26:
                sa6 sa6Var = (sa6) this.b;
                TLRPC.User[] userArr = (TLRPC.User[]) this.c;
                oa5 oa5Var = (oa5) this.d;
                Long l5 = (Long) obj;
                if (l5 == null) {
                    X1 = null;
                } else {
                    X1 = qh7.s1(sa6Var.b).X1(l5);
                }
                userArr[0] = X1;
                if (X1 == null) {
                    sa6Var.c();
                    pvb.x(null, 2131747813, sa6.d(), null);
                    return;
                }
                oa5Var.run();
                return;
            case 27:
                boolean[] zArr2 = (boolean[]) this.b;
                ArrayList[] arrayListArr = (ArrayList[]) this.c;
                sv6 sv6Var = (sv6) this.d;
                ArrayList arrayList7 = (ArrayList) obj;
                if (!zArr2[0]) {
                    arrayListArr[0] = arrayList7;
                    sv6Var.run();
                    zArr2[0] = true;
                    return;
                }
                return;
            case 28:
                String str17 = (String) this.b;
                gf0 gf0Var = (gf0) this.c;
                String str18 = (String) this.d;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                if (tL_messages_stickerSet != null) {
                    ArrayList j2 = yx3.j(str17, null);
                    for (int i9 = 0; i9 < j2.size(); i9++) {
                        ((wx3) j2.get(i9)).c = yx3.c(((wx3) j2.get(i9)).c.toString());
                    }
                    int i10 = 0;
                    while (true) {
                        if (i10 < tL_messages_stickerSet.documents.size()) {
                            document = tL_messages_stickerSet.documents.get(i10);
                            int size2 = j2.size();
                            int i11 = 0;
                            while (i11 < size2) {
                                Object obj4 = j2.get(i11);
                                i11++;
                                wx3 wx3Var = (wx3) obj4;
                                for (int i12 = 0; i12 < tL_messages_stickerSet.packs.size(); i12++) {
                                    if (!tL_messages_stickerSet.packs.get(i12).documents.contains(Long.valueOf(document.id)) || !TextUtils.equals(yx3.c(tL_messages_stickerSet.packs.get(i12).emoticon), wx3Var.c)) {
                                    }
                                }
                            }
                        } else {
                            document = null;
                        }
                        i10++;
                    }
                    if (document != null) {
                        gf0Var.q(sr5.b(document), str18, sr3.f(document, svb.m6, 0.2f, null), document);
                        gf0Var.invalidate();
                        return;
                    }
                    return;
                }
                return;
            default:
                TL_bots.BotInfo[] botInfoArr = (TL_bots.BotInfo[]) this.c;
                ud7 ud7Var = (ud7) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) obj;
                if (!((boolean[]) this.b)[0]) {
                    if (userFull != null) {
                        botInfoArr[0] = userFull.bot_info;
                    }
                    ul.e3(ud7Var);
                    return;
                }
                return;
        }
    }
}
