package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.RectF;
import android.location.Address;
import android.location.Geocoder;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.webkit.WebView;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.messenger.NotificationBadge$ZukHomeBadger;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.m;
public final class wu7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public wu7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        long j;
        long j2;
        int i;
        int i2;
        int i3;
        int i4;
        String G;
        boolean z;
        boolean z2;
        tub O0;
        int i5;
        int i6;
        String M0;
        String a0;
        n41 Q;
        String str;
        mb8 mb8Var;
        mb8 mb8Var2;
        long j3 = 0;
        String str2 = "";
        int i7 = 0;
        switch (this.a) {
            case 0:
                xu7 xu7Var = (xu7) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                try {
                    SerializedData serializedData = new SerializedData();
                    serializedData.writeInt32(1);
                    serializedData.writeInt32(arrayList.size());
                    int size = arrayList.size();
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        Map.Entry entry = (Map.Entry) obj;
                        serializedData.writeString((String) entry.getKey());
                        serializedData.writeString(((yu7) entry.getValue()).a);
                        ((yu7) entry.getValue()).b.serializeToStream(serializedData);
                    }
                    File file = new File(xu7Var.a().getPath() + ".tmp");
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    fileOutputStream.write(serializedData.toByteArray());
                    fileOutputStream.close();
                    serializedData.cleanup();
                    if (!file.renameTo(xu7Var.a())) {
                        tg4.b("news translations: can't save");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 1:
                xu7 xu7Var2 = (xu7) this.b;
                ArrayList arrayList2 = xu7Var2.e;
                tw4 tw4Var = xu7Var2.b;
                for (Map.Entry entry2 : ((LinkedHashMap) this.c).entrySet()) {
                    if (!tw4Var.containsKey(entry2.getKey())) {
                        tw4Var.put((String) entry2.getKey(), (yu7) entry2.getValue());
                    }
                }
                xu7Var2.c = true;
                xu7Var2.d = false;
                ArrayList arrayList3 = new ArrayList(arrayList2);
                arrayList2.clear();
                int size2 = arrayList3.size();
                while (i7 < size2) {
                    Object obj2 = arrayList3.get(i7);
                    i7++;
                    ((Runnable) obj2).run();
                }
                return;
            case 2:
                a.b.sendBroadcast((Intent) this.b);
                a.b.sendBroadcast((Intent) this.c);
                return;
            case 3:
                try {
                    a.b.getContentResolver().call(((NotificationBadge$ZukHomeBadger) this.b).a, "setAppBadgeCount", (String) null, (Bundle) this.c);
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            case 4:
                Uri uri = (Uri) this.b;
                File file2 = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e3) {
                    tg4.g(e3, true);
                }
                if (file2 != null) {
                    try {
                        file2.delete();
                        return;
                    } catch (Exception e4) {
                        tg4.g(e4, true);
                        return;
                    }
                }
                return;
            case 5:
                xx7 xx7Var = (xx7) this.b;
                if (xx7Var.s.remove((String) this.c)) {
                    xx7Var.Z(true);
                    return;
                }
                return;
            case 6:
                ((fy8) this.b).accept((HashSet) this.c);
                return;
            case 7:
                xx7 xx7Var2 = (xx7) this.b;
                xo6 xo6Var = (xo6) this.c;
                ArrayList arrayList4 = xx7Var2.b;
                ArrayList arrayList5 = xx7Var2.a;
                int m = xo6Var.m();
                int i8 = 0;
                boolean z3 = false;
                while (i8 < m) {
                    xo6Var.j(i8);
                    ArrayList arrayList6 = (ArrayList) xo6Var.n(i8);
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size3) {
                            xa7 xa7Var = (xa7) arrayList6.get(i9);
                            j = j3;
                            boolean z4 = xa7Var.J;
                            TLRPC.Message message = xa7Var.k;
                            if (z4) {
                                j2 = xa7.E0(message);
                            } else {
                                long j4 = message.peer_id.channel_id;
                                if (j4 != j) {
                                    j2 = -j4;
                                } else {
                                    j2 = j;
                                }
                            }
                            SparseArray sparseArray = (SparseArray) xx7Var2.c.f(j2);
                            if (sparseArray != null) {
                                xa7 xa7Var2 = (xa7) sparseArray.get(xa7Var.j1());
                                if (xa7Var2 != null && (xa7Var2.I || xa7Var2.J)) {
                                    xa7Var2 = null;
                                }
                                if (xa7Var2 != null) {
                                    sparseArray.put(xa7Var.j1(), xa7Var);
                                    int indexOf = arrayList5.indexOf(xa7Var2);
                                    if (indexOf >= 0) {
                                        arrayList5.set(indexOf, xa7Var);
                                    }
                                    int indexOf2 = arrayList4.indexOf(xa7Var2);
                                    if (indexOf2 >= 0) {
                                        arrayList4.set(indexOf2, xa7Var);
                                    }
                                    z3 = true;
                                }
                                i9++;
                                j3 = j;
                            }
                        } else {
                            j = j3;
                        }
                    }
                    i8++;
                    j3 = j;
                }
                if (z3) {
                    xx7Var2.Z(false);
                    return;
                }
                return;
            case 8:
                ((NotificationsCustomSettingsActivity) this.b).v0((ArrayList) this.c);
                return;
            case 9:
                ((dz0[]) this.b)[0] = null;
                hz7.a = null;
                ((boolean[]) this.c)[0] = true;
                return;
            case 10:
                xa7 xa7Var3 = (xa7) this.c;
                y92 y92Var = ((uz7) this.b).a;
                if (y92Var.getMessageObject() == xa7Var3) {
                    y92Var.e0(xa7Var3, true);
                    y92Var.requestLayout();
                    return;
                }
                return;
            case 11:
                u41.b0((e) this.b).g0((TLRPC.TL_error) this.c, false);
                return;
            case 12:
                ((q28) this.b).h0(((d3f) this.c).d);
                return;
            case 13:
                y58 y58Var = (y58) this.b;
                View view = (View) this.c;
                if (view instanceof n74) {
                    n74 n74Var = (n74) view;
                    n74Var.m();
                    y58Var.x0(n74Var, true);
                    return;
                }
                return;
            case 14:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                bbc bbcVar = (bbc) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, ki6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        bbcVar.geo.lat = fromLocationName.get(0).getLatitude();
                        bbcVar.geo._long = fromLocationName.get(0).getLongitude();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 15:
                i68 i68Var = (i68) this.b;
                i68Var.v = true;
                RectF f = i68Var.f();
                Object obj3 = i68Var.a.b;
                i68Var.w = new cz((ByteBuffer) i68Var.h(i68Var.f(), true, false, false).c, 0, f);
                i68Var.a(false);
                ((pi9) this.c).run();
                return;
            case 16:
                Runnable runnable = (Runnable) this.c;
                hm2[] hm2VarArr = ((PasscodeActivity) this.b).n.f;
                int length = hm2VarArr.length;
                while (i7 < length) {
                    hm2VarArr[i7].E(0.0f);
                    i7++;
                }
                runnable.run();
                return;
            case 17:
                a8 a8Var = (a8) this.c;
                PasscodeActivity passcodeActivity = (PasscodeActivity) ((gb2) this.b).c;
                if (!passcodeActivity.H) {
                    i = 2131747218;
                } else {
                    i = 2131747219;
                }
                a8Var.setText(ki6.M0(i, null));
                if (!passcodeActivity.H) {
                    i2 = 2131232291;
                } else {
                    i2 = 2131232309;
                }
                a8Var.setIcon(i2);
                passcodeActivity.F0();
                if (passcodeActivity.y0()) {
                    passcodeActivity.h.setInputType(524417);
                    nm.Y3(passcodeActivity.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 18:
                ((PasskeysActivity) this.b).h0((uhc) this.c);
                return;
            case 19:
                ((w7f) this.b).a(null, ((Throwable) this.c).getMessage());
                return;
            case 20:
                u98 u98Var = (u98) this.b;
                to7 to7Var = (to7) this.c;
                int[] iArr = u98Var.y;
                rnc rncVar = rnc.secureValueTypeDriverLicense;
                rnc rncVar2 = rnc.secureValueTypeInternalPassport;
                rnc rncVar3 = rnc.secureValueTypePassport;
                rnc rncVar4 = rnc.secureValueTypeIdentityCard;
                byte b = to7Var.a;
                if (b == 2) {
                    if (u98Var.J.type != rncVar4) {
                        int size4 = u98Var.K.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size4) {
                                cnc cncVar = (cnc) u98Var.K.get(i10);
                                if (cncVar.type == rncVar4) {
                                    u98Var.J = cncVar;
                                    u98Var.b2();
                                } else {
                                    i10++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (u98Var.J.type != rncVar3) {
                        int size5 = u98Var.K.size();
                        int i11 = 0;
                        while (true) {
                            if (i11 < size5) {
                                cnc cncVar2 = (cnc) u98Var.K.get(i11);
                                if (cncVar2.type == rncVar3) {
                                    u98Var.J = cncVar2;
                                    u98Var.b2();
                                } else {
                                    i11++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (u98Var.J.type != rncVar2) {
                        int size6 = u98Var.K.size();
                        int i12 = 0;
                        while (true) {
                            if (i12 < size6) {
                                cnc cncVar3 = (cnc) u98Var.K.get(i12);
                                if (cncVar3.type == rncVar2) {
                                    u98Var.J = cncVar3;
                                    u98Var.b2();
                                } else {
                                    i12++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && u98Var.J.type != rncVar) {
                    int size7 = u98Var.K.size();
                    int i13 = 0;
                    while (true) {
                        if (i13 < size7) {
                            cnc cncVar4 = (cnc) u98Var.K.get(i13);
                            if (cncVar4.type == rncVar) {
                                u98Var.J = cncVar4;
                                u98Var.b2();
                            } else {
                                i13++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(to7Var.b)) {
                    u98Var.c0[0].setText(to7Var.b);
                }
                if (!TextUtils.isEmpty(to7Var.d)) {
                    u98Var.c0[1].setText(to7Var.d);
                }
                if (!TextUtils.isEmpty(to7Var.c)) {
                    u98Var.c0[2].setText(to7Var.c);
                }
                if (!TextUtils.isEmpty(to7Var.e)) {
                    u98Var.c0[7].setText(to7Var.e);
                }
                int i14 = to7Var.n;
                if (i14 != 0) {
                    if (i14 != 1) {
                        if (i14 == 2) {
                            u98Var.x = "female";
                            u98Var.c0[4].setText(ki6.M0(2131747134, null));
                        }
                    } else {
                        u98Var.x = "male";
                        u98Var.c0[4].setText(ki6.M0(2131747073, null));
                    }
                }
                if (!TextUtils.isEmpty(to7Var.m)) {
                    String str3 = to7Var.m;
                    u98Var.s = str3;
                    String str4 = (String) u98Var.c1.get(str3);
                    if (str4 != null) {
                        u98Var.c0[5].setText(str4);
                    }
                }
                if (!TextUtils.isEmpty(to7Var.l)) {
                    String str5 = to7Var.l;
                    u98Var.w = str5;
                    String str6 = (String) u98Var.c1.get(str5);
                    if (str6 != null) {
                        u98Var.c0[6].setText(str6);
                    }
                }
                int i15 = to7Var.k;
                if (i15 > 0 && to7Var.j > 0 && to7Var.i > 0) {
                    u98Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i15), Integer.valueOf(to7Var.j), Integer.valueOf(to7Var.i)));
                }
                int i16 = to7Var.h;
                if (i16 > 0 && (i3 = to7Var.g) > 0 && (i4 = to7Var.f) > 0) {
                    iArr[0] = i4;
                    iArr[1] = i3;
                    iArr[2] = i16;
                    u98Var.c0[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i16), Integer.valueOf(to7Var.g), Integer.valueOf(to7Var.f)));
                    return;
                }
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                u98Var.c0[8].setText(ki6.M0(2131747059, null));
                return;
            case 21:
                u98 u98Var2 = (u98) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    p3d p3dVar = (p3d) tLObject;
                    u98Var2.N = p3dVar;
                    if (!TwoStepVerificationActivity.j0(p3dVar, false)) {
                        qk.u0(u98Var2.getParentActivity(), ki6.M0(2131743269, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.n0(u98Var2.N);
                    u98Var2.d2();
                    if (u98Var2.d0[0].getVisibility() == 0) {
                        u98Var2.c0[0].requestFocus();
                        nm.J3(u98Var2.c0[0]);
                    }
                    if (u98Var2.R0 == 1) {
                        u98Var2.M1(true);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                u98 u98Var3 = (u98) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    u98Var3.j1 = true;
                    u98Var3.V0(true);
                    u98Var3.finishFragment();
                    return;
                }
                u98Var3.Y1(false, false);
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    qk.u0(u98Var3.getParentActivity(), ki6.M0(2131743269, null), true);
                    return;
                } else {
                    u98Var3.X1(ki6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 23:
                ((p98) this.b).a.O = ((TLRPC.TL_error) this.c).text;
                return;
            case 24:
                ((m) this.b).R0(false);
                ((View) this.c).callOnClick();
                return;
            case 25:
                m mVar = (m) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                mVar.V0(true, false);
                if (tL_error2 == null) {
                    if (mVar.getParentActivity() != null) {
                        qa8 qa8Var = mVar.h0;
                        if (qa8Var != null) {
                            nm.r(qa8Var);
                            mVar.h0 = null;
                        }
                        mVar.q0();
                        return;
                    }
                    return;
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    by3 by3Var = mVar.W;
                    try {
                        by3Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    nm.F3(2.5f, by3Var, null);
                    by3 by3Var2 = mVar.W;
                    by3Var2.a.setText("");
                    by3Var2.setWillNotDraw(true);
                    return;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.A(tL_error2.text).intValue();
                    if (intValue < 60) {
                        G = ki6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = ki6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    mVar.T0(ki6.M0(2131689472, null), ki6.a0("FloodWaitTime", null, 2131750604, G));
                    return;
                } else {
                    mVar.T0(ki6.M0(2131689472, null), tL_error2.text);
                    return;
                }
            case 26:
                ((m) this.b).D0((mgd) this.c);
                return;
            case 27:
                m mVar2 = (m) this.b;
                TLRPC.Message[] messageArr = (TLRPC.Message[]) this.c;
                Context parentActivity = mVar2.getParentActivity();
                if (parentActivity == null) {
                    parentActivity = a.b;
                }
                if (parentActivity == null) {
                    parentActivity = LaunchActivity.N1;
                }
                if (parentActivity != null) {
                    mVar2.e1 = true;
                    mVar2.j1 = 1;
                    l4c l4cVar = mVar2.f1;
                    boolean z5 = l4cVar instanceof z4c;
                    if (z5 && (((z4c) l4cVar).purpose instanceof s8c)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z5 && (((z4c) l4cVar).purpose instanceof t8c)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z5 && (mb8Var2 = mVar2.d1) != null) {
                        mb8Var2.d(1);
                    }
                    mVar2.q0();
                    if (z5 && (mb8Var = mVar2.d1) != null) {
                        mb8Var.d(mVar2.j1);
                    }
                    long n0 = mVar2.n0();
                    int i17 = (n0 > 0L ? 1 : (n0 == 0L ? 0 : -1));
                    if (i17 > 0) {
                        str2 = n6f.l(mVar2.getMessagesController().b2(Long.valueOf(n0)));
                    } else if (i17 < 0 && (O0 = mVar2.getMessagesController().O0(Long.valueOf(-n0))) != null) {
                        str2 = O0.title;
                    }
                    long m0 = mVar2.m0();
                    if (z5) {
                        if (!z && !z2) {
                            i5 = 2131624238;
                        } else {
                            i5 = 2131624237;
                        }
                    } else {
                        i5 = 2131624135;
                    }
                    int i18 = i5;
                    if (!z5) {
                        M0 = null;
                    } else {
                        if (z2) {
                            i6 = 2131744545;
                        } else if (z) {
                            i6 = 2131744553;
                        } else {
                            i6 = 2131744612;
                        }
                        M0 = ki6.M0(i6, null);
                    }
                    if (z5) {
                        if (z2) {
                            a0 = ki6.H(',', "StarsGiveawaySentPopupInfo", (int) m0);
                        } else {
                            if (z) {
                                str = "StarsGiftSentPopupInfo";
                            } else {
                                str = "StarsAcquiredInfo";
                            }
                            a0 = ki6.K(str, (int) m0, ',', str2);
                        }
                    } else {
                        a0 = ki6.a0(null, null, 2131746966, mVar2.V0[0], mVar2.u0);
                    }
                    SpannableStringBuilder X2 = nm.X2(a0);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        u41 b0 = u41.b0(T);
                        if (i17 != 0 && M0 != null && !z2) {
                            Q = b0.L(i18, M0, X2, ki6.M0(2131742998, null), new y57((byte) 2, n0));
                        } else {
                            String str7 = M0;
                            if (str7 != null) {
                                Q = b0.I(i18, str7, X2);
                            } else {
                                Q = b0.Q(i18, 36, X2);
                            }
                        }
                        n41 n41Var = Q;
                        n41Var.s = false;
                        n41Var.j = 5000;
                        if (messageArr[0] != null) {
                            e93 e93Var = new e93(mVar2, n41Var, z, messageArr, (byte) 4);
                            s31 s31Var = n41Var.e;
                            if (s31Var != null) {
                                s31Var.setOnClickListener(e93Var);
                            }
                        }
                        n41Var.k(z2);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                m mVar3 = (m) this.b;
                hfd hfdVar = (hfd) this.c;
                d8f d8fVar = mVar3.h1;
                if (d8fVar != null) {
                    d8fVar.a(hfdVar);
                }
                mVar3.R0(false);
                mVar3.D0 = true;
                mVar3.V0(true, true);
                ry2 ry2Var = mVar3.r;
                if (ry2Var != null) {
                    ry2Var.setVisibility(0);
                }
                r7 r7Var = mVar3.n;
                if (r7Var != null) {
                    r7Var.setEnabled(false);
                    mVar3.n.getContentView().setVisibility(4);
                }
                mVar3.getMessagesController().h4 = new ew2(mVar3, mVar3.getParentLayout(), mVar3.getParentActivity(), (byte) 21);
                WebView webView = mVar3.x;
                if (webView != null) {
                    webView.setVisibility(0);
                    WebView webView2 = mVar3.x;
                    String str8 = hfdVar.url;
                    mVar3.y = str8;
                    webView2.loadUrl(str8);
                }
                mVar3.e1 = true;
                mVar3.j1 = 3;
                mb8 mb8Var3 = mVar3.d1;
                if (mb8Var3 != null) {
                    mb8Var3.d(3);
                    return;
                }
                return;
            default:
                uc8 uc8Var = (uc8) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                int size8 = arrayList7.size();
                while (i7 < size8) {
                    Object obj4 = arrayList7.get(i7);
                    i7++;
                    gj7 messagesController = uc8Var.getMessagesController();
                    messagesController.D4++;
                    messagesController.E4++;
                    uc8Var.getConnectionsManager().sendRequest((end) obj4, new ld7(messagesController, (byte) 27));
                }
                return;
        }
    }
}
