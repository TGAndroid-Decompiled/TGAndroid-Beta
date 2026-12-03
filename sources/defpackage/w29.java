package defpackage;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.SessionsActivity;
public final class w29 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public w29(Context context, TL_stars.StarsTransaction starsTransaction) {
        this.a = (byte) 22;
        this.b = context;
        this.c = starsTransaction;
    }

    @Override
    public final void onClick(View view) {
        String str;
        rfd rfdVar;
        TL_stars.SavedStarGift savedStarGift;
        int i;
        c9b j;
        rfd rfdVar2 = null;
        CharSequence charSequence = null;
        r12 = null;
        uwa uwaVar = null;
        boolean z = false;
        switch (this.a) {
            case 0:
                z29 z29Var = (z29) this.c;
                Context context = (Context) this.b;
                StringBuilder sb = new StringBuilder();
                String obj = z29Var.a[0].getText().toString();
                String obj2 = z29Var.a[3].getText().toString();
                String obj3 = z29Var.a[2].getText().toString();
                String obj4 = z29Var.a[1].getText().toString();
                String obj5 = z29Var.a[4].getText().toString();
                try {
                    if (z29Var.w == 3) {
                        la6 a = t29.a();
                        a.o(z29Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        z29Var.b0(context, a.c().e());
                        return;
                    }
                    if (!TextUtils.isEmpty(obj)) {
                        sb.append("server=");
                        sb.append(URLEncoder.encode(obj, "UTF-8"));
                    }
                    if (!TextUtils.isEmpty(obj4)) {
                        if (sb.length() != 0) {
                            sb.append("&");
                        }
                        sb.append("port=");
                        sb.append(URLEncoder.encode(obj4, "UTF-8"));
                    }
                    if (z29Var.w == 2) {
                        str = "https://t.me/proxy?";
                        if (sb.length() != 0) {
                            sb.append("&");
                        }
                        sb.append("secret=");
                        sb.append(URLEncoder.encode(obj5, "UTF-8"));
                    } else {
                        str = "https://t.me/socks?";
                        if (!TextUtils.isEmpty(obj3)) {
                            if (sb.length() != 0) {
                                sb.append("&");
                            }
                            sb.append("user=");
                            sb.append(URLEncoder.encode(obj3, "UTF-8"));
                        }
                        if (!TextUtils.isEmpty(obj2)) {
                            if (sb.length() != 0) {
                                sb.append("&");
                            }
                            sb.append("pass=");
                            sb.append(URLEncoder.encode(obj2, "UTF-8"));
                        }
                    }
                    if (sb.length() != 0) {
                        z29Var.b0(context, str.concat(sb.toString()));
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 1:
                u39 u39Var = (u39) this.c;
                Context context2 = (Context) this.b;
                Uri C0 = pl.C0(u39Var.h1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (C0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", C0);
                    try {
                        pl.X(context2).startActivityForResult(Intent.createChooser(intent, u39Var.k0.getText()), 500);
                        return;
                    } catch (ActivityNotFoundException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                return;
            case 2:
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.putExtra("android.intent.extra.TEXT", (String) this.c);
                Intent createChooser = Intent.createChooser(intent2, qf6.M0(2131745170, null));
                createChooser.setFlags(268435456);
                ((Context) this.b).startActivity(createChooser);
                return;
            case 3:
                ta9 ta9Var = (ta9) this.c;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                ArrayList arrayList = ta9Var.O1;
                if (!arrayList.isEmpty()) {
                    t45 t45Var = ta9Var.R1;
                    if (!t45Var.R) {
                        t45Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj6 = arrayList.get(i2);
                            i2++;
                            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj6;
                            arrayList2.add(Integer.valueOf(tL_myBoost.slot));
                            hashSet.add(Long.valueOf(vh3.n(tL_myBoost.peer)));
                        }
                        mo0.a(chat.id, arrayList2, new jv0(ta9Var, chat, arrayList2, hashSet, (byte) 17), new lm7(ta9Var, (byte) 27));
                        return;
                    }
                    return;
                }
                return;
            case 4:
                ((yi9) this.c).g0((bi9) this.b);
                return;
            case 5:
                xi9 xi9Var = (xi9) this.c;
                wi9 wi9Var = (wi9) this.b;
                dy5 I = dy5.I(xi9Var.c, xi9Var.H0, xi9Var.R1);
                I.b(2131231897, qf6.M0(2131745850, null), new ti9(wi9Var, (byte) 3), false);
                I.b(2131231895, qf6.M0(2131745854, null), new ti9(wi9Var, (byte) 4), false);
                I.b(2131231896, qf6.M0(2131745852, null), new ti9(wi9Var, (byte) 5), false);
                I.t = false;
                I.j0 = true;
                I.d0(0.0f, pl.M(-8.0f));
                I.c0();
                return;
            case 6:
                ((hm9) this.c).k0((Context) this.b, view);
                return;
            case 7:
                n5a n5aVar = (n5a) this.c;
                Context context3 = (Context) this.b;
                if (n5aVar.x == null) {
                    boolean[] zArr = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    k2a k2aVar = new k2a(n5aVar, zArr, (byte) 2);
                    Pattern pattern = rj.a;
                    if (context3 != null) {
                        int w0 = wtb.w0(null, wtb.j5, false);
                        int w02 = wtb.w0(null, wtb.h5, false);
                        wtb.w0(null, wtb.Aj, false);
                        wtb.w0(null, wtb.Ej, false);
                        wtb.w0(null, wtb.E8, false);
                        wtb.w0(null, wtb.G8, false);
                        wtb.w0(null, wtb.i6, false);
                        int w03 = wtb.w0(null, wtb.Ji, false);
                        int w04 = wtb.w0(null, wtb.Fi, false);
                        int w05 = wtb.w0(null, wtb.Hi, false);
                        rfd rfdVar3 = new rfd(context3, null);
                        ((ly0) rfdVar3.a).u0 = false;
                        fv7 fv7Var = new fv7(context3, null);
                        fv7Var.setTextColor(w0);
                        fv7Var.setTextOffset(pl.M(10.0f));
                        fv7Var.setItemCount(5);
                        fv7 fv7Var2 = new fv7(context3, null);
                        fv7Var2.setItemCount(5);
                        fv7Var2.setTextColor(w0);
                        fv7Var2.setTextOffset(-pl.M(10.0f));
                        fv7 fv7Var3 = new fv7(context3, null);
                        fv7Var3.setItemCount(5);
                        fv7Var3.setTextColor(w0);
                        fv7Var3.setTextOffset(-pl.M(34.0f));
                        ii iiVar = new ii(context3, fv7Var, fv7Var2, fv7Var3, (byte) 4);
                        iiVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context3);
                        iiVar.addView(frameLayout, sye.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context3);
                        textView.setText(qf6.M0(2131745238, null));
                        textView.setTextColor(w0);
                        zt2.s(textView, 1, 20.0f);
                        frameLayout.addView(textView, sye.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new p8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context3);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        iiVar.addView(linearLayout, sye.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        xb xbVar = new xb(context3, (byte) 4);
                        linearLayout.addView(fv7Var, sye.l(0.5f, 0, 270));
                        fv7Var.setMinValue(0);
                        fv7Var.setMaxValue(365);
                        fv7Var.setWrapSelectorWheel(false);
                        fv7Var.setFormatter(new jg((byte) 4));
                        qe qeVar = new qe(fv7Var, fv7Var2, fv7Var3, (byte) 2);
                        fv7Var.setOnValueChangedListener(qeVar);
                        fv7Var2.setMinValue(0);
                        fv7Var2.setMaxValue(23);
                        linearLayout.addView(fv7Var2, sye.l(0.2f, 0, 270));
                        fv7Var2.setFormatter(new jg((byte) 5));
                        fv7Var2.setOnValueChangedListener(qeVar);
                        fv7Var3.setMinValue(0);
                        fv7Var3.setMaxValue(59);
                        fv7Var3.setValue(0);
                        fv7Var3.setFormatter(new jg((byte) 6));
                        linearLayout.addView(fv7Var3, sye.l(0.3f, 0, 270));
                        fv7Var3.setOnValueChangedListener(qeVar);
                        if (currentTimeMillis > 0 && currentTimeMillis != 2147483646) {
                            long j2 = currentTimeMillis * 1000;
                            rfdVar = rfdVar3;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            int timeInMillis = (int) ((j2 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j2);
                            if (timeInMillis >= 0) {
                                fv7Var3.setValue(calendar.get(12));
                                fv7Var2.setValue(calendar.get(11));
                                fv7Var.setValue(timeInMillis);
                            }
                        } else {
                            rfdVar = rfdVar3;
                        }
                        rj.g(null, null, 0L, 0L, 0, fv7Var, fv7Var2, fv7Var3);
                        xbVar.setPadding(pl.M(34.0f), 0, pl.M(34.0f), 0);
                        xbVar.setGravity(17);
                        xbVar.setTextColor(w03);
                        xbVar.setTextSize(1, 14.0f);
                        xbVar.setTypeface(pl.o());
                        int M = pl.M(8.0f);
                        xbVar.setBackgroundDrawable(wtb.i0(M, M, M, M, w04, w05, w05));
                        xbVar.setText(qf6.M0(2131745240, null));
                        iiVar.addView(xbVar, sye.t(-1, 48, 83, 16, 15, 16, 16));
                        rfd rfdVar4 = rfdVar;
                        rfdVar2 = rfdVar4;
                        xbVar.setOnClickListener(new fg(fv7Var, fv7Var2, fv7Var3, calendar, k2aVar, rfdVar4, (byte) 1));
                        ly0 ly0Var = (ly0) rfdVar2.a;
                        ly0Var.N = iiVar;
                        ly0Var.show();
                        ly0Var.o0(w02);
                        ly0Var.H(w02);
                    }
                    pf pfVar = new pf(n5aVar, zArr, (byte) 14);
                    ly0 ly0Var2 = (ly0) rfdVar2.a;
                    ly0Var2.G0 = pfVar;
                    ly0Var2.show();
                    n5aVar.x = ly0Var2;
                    n5aVar.a(false);
                    return;
                }
                return;
            case 8:
                s7a s7aVar = (s7a) this.c;
                h71 h71Var = (h71) this.b;
                HashSet hashSet2 = s7aVar.Q1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = s7aVar.P1.l;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 < size2) {
                                Object obj7 = arrayList4.get(i3);
                                i3++;
                                savedStarGift = (TL_stars.SavedStarGift) obj7;
                                int i4 = savedStarGift.msg_id;
                                if (i4 != 0) {
                                    if (i4 == longValue) {
                                    }
                                }
                                if (savedStarGift.saved_id == longValue) {
                                }
                            } else {
                                savedStarGift = null;
                            }
                        }
                        if (savedStarGift != null) {
                            arrayList3.add(savedStarGift);
                        }
                    }
                    h71Var.a(arrayList3);
                    s7aVar.dismiss();
                    return;
                }
                return;
            case 9:
                t2b t2bVar = ((r7a) this.c).c.P1;
                t2bVar.e = !t2bVar.e;
                ((q7a) this.b).run();
                t2bVar.k(true);
                return;
            case 10:
                v7a v7aVar = (v7a) this.c;
                ky7 ky7Var = (ky7) this.b;
                if (v7aVar.Q1.g() != 0) {
                    ky7Var.a(new ArrayList(v7aVar.R1.values()));
                    v7aVar.dismiss();
                    return;
                }
                return;
            case 11:
                s9a s9aVar = (s9a) this.c;
                pw9 pw9Var = (pw9) this.b;
                b61 b61Var = s9aVar.l1;
                if (b61Var.e0 && !b61Var.R) {
                    pl.v1(s9aVar.i1);
                    b61Var.setLoading(true);
                    pw9Var.a(s9aVar.u1);
                    return;
                }
                return;
            case 12:
                SessionsActivity sessionsActivity = (SessionsActivity) this.c;
                sessionsActivity.getClass();
                ((AlertDialog$Builder) this.b).a.M0.run();
                Integer num = (Integer) view.getTag();
                if (num.intValue() == 0) {
                    i = 7;
                } else if (num.intValue() == 1) {
                    i = 90;
                } else if (num.intValue() == 2) {
                    i = 183;
                } else if (num.intValue() == 3) {
                    i = 365;
                } else {
                    i = 0;
                }
                TL_account.setAuthorizationTTL setauthorizationttl = new TL_account.setAuthorizationTTL();
                setauthorizationttl.authorization_ttl_days = i;
                sessionsActivity.s = i;
                kga kgaVar = sessionsActivity.a;
                if (kgaVar != null) {
                    kgaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(setauthorizationttl, new og2((byte) 0));
                return;
            case 13:
                bra braVar = (bra) this.c;
                q7 q7Var = (q7) this.b;
                if (q7Var.getFilter().h) {
                    if (!q7Var.a.f) {
                        q7Var.setSelectedForDelete(true);
                        return;
                    } else {
                        braVar.W(q7Var.getFilter());
                        return;
                    }
                }
                return;
            case 14:
                oua ouaVar = (oua) this.c;
                nua nuaVar = (nua) this.b;
                String str2 = nuaVar.a;
                if (!nuaVar.b0) {
                    if (!nuaVar.d0) {
                        if (nuaVar.c0) {
                            DictationAsr.O(str2);
                            if (DictationAsr.y()) {
                                DictationAsr.i0(str2);
                            } else {
                                DictationAsr.k0(str2, true);
                            }
                        } else {
                            DictationAsr.t(nuaVar.h, str2);
                        }
                    }
                } else if (DictationAsr.y()) {
                    DictationAsr.i0(str2);
                } else {
                    DictationAsr.k0(str2, !DictationAsr.C(str2));
                }
                nuaVar.e();
                ouaVar.i0();
                return;
            case 15:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                editTextBoldCursor.setText(f5b.K0(((Long) this.b).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                return;
            case 16:
                ywa ywaVar = (ywa) this.c;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.b;
                swa swaVar = ywaVar.f2;
                int i5 = ywaVar.q2;
                if (i5 == 2) {
                    swaVar.setPreviewingAttributes(arrayList5);
                    ywaVar.W0(1);
                    return;
                } else if (i5 == 1) {
                    uwa uwaVar2 = new uwa(swaVar.getUpgradeBackdropAttribute(), swaVar.getUpgradePatternAttribute(), swaVar.getUpgradeImageViewAttribute());
                    ywaVar.k2 = uwaVar2;
                    swaVar.setPreviewAttributes(uwaVar2);
                    ywaVar.W0(2);
                    return;
                } else {
                    return;
                }
            case 17:
                uwa uwaVar3 = (uwa) this.b;
                ywa ywaVar2 = ((twa) this.c).Q;
                int i6 = ywaVar2.q2;
                swa swaVar2 = ywaVar2.f2;
                if (i6 == 1) {
                    ywaVar2.k2 = new uwa(swaVar2.getUpgradeBackdropAttribute(), swaVar2.getUpgradePatternAttribute(), swaVar2.getUpgradeImageViewAttribute());
                    ywaVar2.W0(2);
                }
                int i7 = ywaVar2.a2.s;
                uwa uwaVar4 = ywaVar2.k2;
                if (uwaVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = uwaVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = uwaVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = uwaVar4.b;
                    if (i7 == 1) {
                        uwaVar = new uwa(uwaVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        uwaVar = new uwa(stargiftattributebackdrop, uwaVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        uwaVar = new uwa(stargiftattributebackdrop, stargiftattributepattern, uwaVar3.c);
                    }
                }
                ywaVar2.k2 = uwaVar;
                swaVar2.setPreviewAttributes(uwaVar);
                ywaVar2.Y0();
                return;
            case 18:
                q0b q0bVar = (q0b) this.c;
                boolean z2 = !q0bVar.r3;
                q0bVar.r3 = z2;
                ((ji2) this.b).c(z2, true);
                return;
            case 19:
                l11.w(((q0b) this.c).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.b).fragment_listed_url, false);
                return;
            case 20:
                ((q0b) this.c).o2((CharSequence) this.b);
                return;
            case 21:
                pza pzaVar = (pza) this.c;
                stb stbVar = (stb) this.b;
                if (pzaVar.F.getAlpha() >= 1.0f && !pzaVar.i0 && !pzaVar.k0 && pzaVar.e0 != null) {
                    new ywa(pzaVar.getContext(), stbVar, pzaVar.a0, pzaVar.d0, pzaVar.e0, true).show();
                    return;
                }
                return;
            case 22:
                l11.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                return;
            case 23:
                p7b p7bVar = ((u6b) this.c).e0;
                p7bVar.getOrCreateStoryViewer().G(p7bVar.getParentActivity(), ((m7b) this.b).b(), p7bVar.D0, fcb.a(p7bVar.T));
                return;
            case 24:
                y6b y6bVar = (y6b) this.c;
                n86 n86Var = (n86) this.b;
                int i8 = y6bVar.c;
                z6b z6bVar = y6bVar.d;
                ln4 ln4Var = y6bVar.a;
                if (ln4Var.c) {
                    ArrayList arrayList6 = z6bVar.n;
                    ng0 ng0Var = z6bVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size3) {
                            if (i9 == i8 || !((y6b) arrayList6.get(i9)).a.c || !((y6b) arrayList6.get(i9)).a.b) {
                                i9++;
                            }
                        } else {
                            z = true;
                        }
                    }
                    z6bVar.f();
                    if (z) {
                        pl.B3(ln4Var);
                        return;
                    }
                    ln4Var.setChecked(!ln4Var.b);
                    n86Var.n = ln4Var.b;
                    z6bVar.b.z();
                    if (z6bVar.r.c > 0 && i8 < ng0Var.d.size()) {
                        ((n86) ng0Var.d.get(i8)).n = ln4Var.b;
                        ng0Var.z();
                        return;
                    }
                    return;
                }
                return;
            case 25:
                f9b f9bVar = (f9b) this.c;
                p62 p62Var = (p62) this.b;
                c9b[] c9bVarArr = f9bVar.I;
                if (c9bVarArr != null && c9bVarArr.length != 0 && f9bVar.J != null && (j = f9bVar.j(f9bVar.o0, f9bVar.p0)) != null) {
                    p62Var.a(j);
                    return;
                }
                return;
            case 26:
                py2.e().l(((jab) this.c).r.c2);
                py2.e().n((r8b) this.b);
                return;
            case 27:
                meb mebVar = (meb) this.c;
                ieb iebVar = (ieb) this.b;
                cw3 cw3Var = mebVar.P1;
                try {
                    charSequence = ((ClipboardManager) mebVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(mebVar.getContext());
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
                if (charSequence != null) {
                    cw3Var.d.setText(charSequence.toString());
                    bw3 bw3Var = cw3Var.d;
                    bw3Var.setSelection(0, bw3Var.getText().length());
                }
                iebVar.run();
                return;
            case 28:
                ohb ohbVar = (ohb) this.c;
                new yeb((Activity) this.b, ohbVar.c, true, ohbVar.y0, new yfb(ohbVar, (byte) 21), ohbVar.a).show();
                return;
            default:
                ((xl3) this.c).a((TLRPC.TL_payments_checkedGiftCode) this.b);
                return;
        }
    }

    public w29(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}
