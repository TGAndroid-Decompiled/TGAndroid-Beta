package defpackage;

import android.content.Intent;
import android.graphics.RectF;
import android.location.Address;
import android.location.Geocoder;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
public final class y18 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public y18(Object obj, Object obj2, byte b) {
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
        int i5 = 0;
        switch (this.a) {
            case 0:
                ((bx0) this.b).a((String) this.c);
                return;
            case 1:
                c28 c28Var = (c28) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                try {
                    SerializedData serializedData = new SerializedData();
                    serializedData.writeInt32(1);
                    serializedData.writeInt32(arrayList.size());
                    int size = arrayList.size();
                    while (i5 < size) {
                        Object obj = arrayList.get(i5);
                        i5++;
                        Map.Entry entry = (Map.Entry) obj;
                        serializedData.writeString((String) entry.getKey());
                        serializedData.writeString(((d28) entry.getValue()).a);
                        ((d28) entry.getValue()).b.serializeToStream(serializedData);
                    }
                    File file = new File(c28Var.a().getPath() + ".tmp");
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    fileOutputStream.write(serializedData.toByteArray());
                    fileOutputStream.close();
                    serializedData.cleanup();
                    if (!file.renameTo(c28Var.a())) {
                        mk4.b("news translations: can't save");
                        return;
                    }
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 2:
                c28 c28Var2 = (c28) this.b;
                ArrayList arrayList2 = c28Var2.e;
                t05 t05Var = c28Var2.b;
                for (Map.Entry entry2 : ((LinkedHashMap) this.c).entrySet()) {
                    if (!t05Var.containsKey(entry2.getKey())) {
                        t05Var.put((String) entry2.getKey(), (d28) entry2.getValue());
                    }
                }
                c28Var2.c = true;
                c28Var2.d = false;
                ArrayList arrayList3 = new ArrayList(arrayList2);
                arrayList2.clear();
                int size2 = arrayList3.size();
                while (i5 < size2) {
                    Object obj2 = arrayList3.get(i5);
                    i5++;
                    ((Runnable) obj2).run();
                }
                return;
            case 3:
                a.b.sendBroadcast((Intent) this.b);
                a.b.sendBroadcast((Intent) this.c);
                return;
            case 4:
                try {
                    a.b.getContentResolver().call(((NotificationBadge$ZukHomeBadger) this.b).a, "setAppBadgeCount", (String) null, (Bundle) this.c);
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 5:
                Uri uri = (Uri) this.b;
                File file2 = (File) this.c;
                try {
                    a.b.revokeUriPermission(uri, 1);
                } catch (Exception e3) {
                    mk4.g(e3, true);
                }
                if (file2 != null) {
                    try {
                        file2.delete();
                        return;
                    } catch (Exception e4) {
                        mk4.g(e4, true);
                        return;
                    }
                }
                return;
            case 6:
                c58 c58Var = (c58) this.b;
                if (c58Var.s.remove((String) this.c)) {
                    c58Var.Z(true);
                    return;
                }
                return;
            case 7:
                ((t69) this.b).accept((HashSet) this.c);
                return;
            case 8:
                c58 c58Var2 = (c58) this.b;
                fv6 fv6Var = (fv6) this.c;
                ArrayList arrayList4 = c58Var2.b;
                ArrayList arrayList5 = c58Var2.a;
                int m = fv6Var.m();
                boolean z = false;
                for (int i6 = 0; i6 < m; i6++) {
                    fv6Var.j(i6);
                    ArrayList arrayList6 = (ArrayList) fv6Var.n(i6);
                    int size3 = arrayList6.size();
                    for (int i7 = 0; i7 < size3; i7++) {
                        vh7 vh7Var = (vh7) arrayList6.get(i7);
                        boolean z2 = vh7Var.J;
                        TLRPC.Message message = vh7Var.k;
                        if (z2) {
                            j = vh7.E0(message);
                        } else {
                            long j3 = message.peer_id.channel_id;
                            if (j3 != 0) {
                                j = -j3;
                            } else {
                                j = 0;
                            }
                        }
                        SparseArray sparseArray = (SparseArray) c58Var2.c.f(j);
                        if (sparseArray != null) {
                            vh7 vh7Var2 = (vh7) sparseArray.get(vh7Var.i1());
                            if (vh7Var2 != null && (vh7Var2.I || vh7Var2.J)) {
                                vh7Var2 = null;
                            }
                            if (vh7Var2 != null) {
                                sparseArray.put(vh7Var.i1(), vh7Var);
                                int indexOf = arrayList5.indexOf(vh7Var2);
                                if (indexOf >= 0) {
                                    arrayList5.set(indexOf, vh7Var);
                                }
                                int indexOf2 = arrayList4.indexOf(vh7Var2);
                                if (indexOf2 >= 0) {
                                    arrayList4.set(indexOf2, vh7Var);
                                }
                                z = true;
                            }
                        }
                    }
                }
                if (z) {
                    c58Var2.Z(false);
                    return;
                }
                return;
            case 9:
                ((NotificationsCustomSettingsActivity) this.b).v0((ArrayList) this.c);
                return;
            case 10:
                ((d01[]) this.b)[0] = null;
                o68.a = null;
                ((boolean[]) this.c)[0] = true;
                return;
            case 11:
                vh7 vh7Var3 = (vh7) this.c;
                ac2 ac2Var = ((b78) this.b).a;
                if (ac2Var.getMessageObject() == vh7Var3) {
                    ac2Var.c0(vh7Var3, true);
                    ac2Var.requestLayout();
                    return;
                }
                return;
            case 12:
                x51.b0((e) this.b).g0((TLRPC.TL_error) this.c, false);
                return;
            case 13:
                f78 f78Var = (f78) this.b;
                wx6 wx6Var = (wx6) this.c;
                f78Var.c = wx6Var;
                StringBuilder sb = new StringBuilder("release ");
                sb.append(wx6Var.b);
                sb.append(", ");
                f78Var.e = ayb.j(sb, ((long[]) wx6Var.d).length, " packs");
                f78Var.h0();
                return;
            case 14:
                f78 f78Var2 = (f78) this.b;
                File[] listFiles = ((ay6) this.c).b.listFiles();
                if (listFiles != null) {
                    int length = listFiles.length;
                    j2 = 0;
                    while (i5 < length) {
                        File file3 = listFiles[i5];
                        if (file3.getName().endsWith(".bin") || file3.getName().contains(".mask")) {
                            file3.delete();
                            j2 = file3.length() + j2;
                        }
                        i5++;
                    }
                } else {
                    j2 = 0;
                }
                an.h3(new hv(f78Var2, j2, (byte) 22));
                return;
            case 15:
                ((ga8) this.b).h0(((lce) this.c).d);
                return;
            case 16:
                sd8 sd8Var = (sd8) this.b;
                View view = (View) this.c;
                if (view instanceof db4) {
                    db4 db4Var = (db4) view;
                    db4Var.m();
                    sd8Var.x0(db4Var, true);
                    return;
                }
                return;
            case 17:
                TLRPC.MessageMedia messageMedia = (TLRPC.MessageMedia) this.b;
                TL_stories.TL_mediaAreaGeoPoint tL_mediaAreaGeoPoint = (TL_stories.TL_mediaAreaGeoPoint) this.c;
                try {
                    List<Address> fromLocationName = new Geocoder(a.b, qo6.D0().y).getFromLocationName(messageMedia.title, 1);
                    if (fromLocationName.size() > 0) {
                        tL_mediaAreaGeoPoint.geo.lat = fromLocationName.get(0).getLatitude();
                        tL_mediaAreaGeoPoint.geo._long = fromLocationName.get(0).getLongitude();
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 18:
                ce8 ce8Var = (ce8) this.b;
                ce8Var.v = true;
                RectF f = ce8Var.f();
                Object obj3 = ce8Var.a.b;
                ce8Var.w = new rz((ByteBuffer) ce8Var.h(ce8Var.f(), true, false, false).c, 0, f);
                ce8Var.a(false);
                ((ur9) this.c).run();
                return;
            case 19:
                Runnable runnable = (Runnable) this.c;
                wo2[] wo2VarArr = ((PasscodeActivity) this.b).n.f;
                int length2 = wo2VarArr.length;
                while (i5 < length2) {
                    wo2VarArr[i5].E(0.0f);
                    i5++;
                }
                runnable.run();
                return;
            case 20:
                c8 c8Var = (c8) this.c;
                PasscodeActivity passcodeActivity = (PasscodeActivity) ((ef8) this.b).c;
                if (!passcodeActivity.H) {
                    i = 2131747218;
                } else {
                    i = 2131747219;
                }
                c8Var.setText(qo6.M0(i, null));
                if (!passcodeActivity.H) {
                    i2 = 2131232291;
                } else {
                    i2 = 2131232309;
                }
                c8Var.setIcon(i2);
                passcodeActivity.F0();
                if (passcodeActivity.y0()) {
                    passcodeActivity.h.setInputType(524417);
                    an.Y3(passcodeActivity.s, true, 0.1f, true, false);
                    return;
                }
                return;
            case 21:
                ((PasskeysActivity) this.b).h0((m6c) this.c);
                return;
            case 22:
                ((jhe) this.b).a(null, ((Throwable) this.c).getMessage());
                return;
            case 23:
                rh8 rh8Var = (rh8) this.b;
                xv7 xv7Var = (xv7) this.c;
                int[] iArr = rh8Var.y;
                byte b = xv7Var.a;
                if (b == 2) {
                    if (!(rh8Var.J.type instanceof TLRPC.TL_secureValueTypeIdentityCard)) {
                        int size4 = rh8Var.K.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 < size4) {
                                e8c e8cVar = (e8c) rh8Var.K.get(i8);
                                if (e8cVar.type instanceof TLRPC.TL_secureValueTypeIdentityCard) {
                                    rh8Var.J = e8cVar;
                                    rh8Var.b2();
                                } else {
                                    i8++;
                                }
                            }
                        }
                    }
                } else if (b == 1) {
                    if (!(rh8Var.J.type instanceof TLRPC.TL_secureValueTypePassport)) {
                        int size5 = rh8Var.K.size();
                        int i9 = 0;
                        while (true) {
                            if (i9 < size5) {
                                e8c e8cVar2 = (e8c) rh8Var.K.get(i9);
                                if (e8cVar2.type instanceof TLRPC.TL_secureValueTypePassport) {
                                    rh8Var.J = e8cVar2;
                                    rh8Var.b2();
                                } else {
                                    i9++;
                                }
                            }
                        }
                    }
                } else if (b == 3) {
                    if (!(rh8Var.J.type instanceof TLRPC.TL_secureValueTypeInternalPassport)) {
                        int size6 = rh8Var.K.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 < size6) {
                                e8c e8cVar3 = (e8c) rh8Var.K.get(i10);
                                if (e8cVar3.type instanceof TLRPC.TL_secureValueTypeInternalPassport) {
                                    rh8Var.J = e8cVar3;
                                    rh8Var.b2();
                                } else {
                                    i10++;
                                }
                            }
                        }
                    }
                } else if (b == 4 && !(rh8Var.J.type instanceof TLRPC.TL_secureValueTypeDriverLicense)) {
                    int size7 = rh8Var.K.size();
                    int i11 = 0;
                    while (true) {
                        if (i11 < size7) {
                            e8c e8cVar4 = (e8c) rh8Var.K.get(i11);
                            if (e8cVar4.type instanceof TLRPC.TL_secureValueTypeDriverLicense) {
                                rh8Var.J = e8cVar4;
                                rh8Var.b2();
                            } else {
                                i11++;
                            }
                        }
                    }
                }
                if (!TextUtils.isEmpty(xv7Var.b)) {
                    rh8Var.c0[0].setText(xv7Var.b);
                }
                if (!TextUtils.isEmpty(xv7Var.d)) {
                    rh8Var.c0[1].setText(xv7Var.d);
                }
                if (!TextUtils.isEmpty(xv7Var.c)) {
                    rh8Var.c0[2].setText(xv7Var.c);
                }
                if (!TextUtils.isEmpty(xv7Var.e)) {
                    rh8Var.c0[7].setText(xv7Var.e);
                }
                int i12 = xv7Var.n;
                if (i12 != 0) {
                    if (i12 != 1) {
                        if (i12 == 2) {
                            rh8Var.x = "female";
                            rh8Var.c0[4].setText(qo6.M0(2131747134, null));
                        }
                    } else {
                        rh8Var.x = "male";
                        rh8Var.c0[4].setText(qo6.M0(2131747073, null));
                    }
                }
                if (!TextUtils.isEmpty(xv7Var.m)) {
                    String str = xv7Var.m;
                    rh8Var.s = str;
                    String str2 = (String) rh8Var.c1.get(str);
                    if (str2 != null) {
                        rh8Var.c0[5].setText(str2);
                    }
                }
                if (!TextUtils.isEmpty(xv7Var.l)) {
                    String str3 = xv7Var.l;
                    rh8Var.w = str3;
                    String str4 = (String) rh8Var.c1.get(str3);
                    if (str4 != null) {
                        rh8Var.c0[6].setText(str4);
                    }
                }
                int i13 = xv7Var.k;
                if (i13 > 0 && xv7Var.j > 0 && xv7Var.i > 0) {
                    rh8Var.c0[3].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i13), Integer.valueOf(xv7Var.j), Integer.valueOf(xv7Var.i)));
                }
                int i14 = xv7Var.h;
                if (i14 > 0 && (i3 = xv7Var.g) > 0 && (i4 = xv7Var.f) > 0) {
                    iArr[0] = i4;
                    iArr[1] = i3;
                    iArr[2] = i14;
                    rh8Var.c0[8].setText(String.format(Locale.US, "%02d.%02d.%d", Integer.valueOf(i14), Integer.valueOf(xv7Var.g), Integer.valueOf(xv7Var.f)));
                    return;
                }
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                rh8Var.c0[8].setText(qo6.M0(2131747059, null));
                return;
            case 24:
                rh8 rh8Var2 = (rh8) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject != null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    rh8Var2.N = password;
                    if (!TwoStepVerificationActivity.j0(password, false)) {
                        dl.u0(rh8Var2.getParentActivity(), qo6.M0(2131743269, null), true);
                        return;
                    }
                    TwoStepVerificationActivity.n0(rh8Var2.N);
                    rh8Var2.d2();
                    if (rh8Var2.d0[0].getVisibility() == 0) {
                        rh8Var2.c0[0].requestFocus();
                        an.J3(rh8Var2.c0[0]);
                    }
                    if (rh8Var2.R0 == 1) {
                        rh8Var2.M1(true);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                rh8 rh8Var3 = (rh8) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (tL_error == null) {
                    rh8Var3.j1 = true;
                    rh8Var3.V0(true);
                    rh8Var3.finishFragment();
                    return;
                }
                rh8Var3.Y1(false, false);
                if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                    dl.u0(rh8Var3.getParentActivity(), qo6.M0(2131743269, null), true);
                    return;
                } else {
                    rh8Var3.X1(qo6.M0(2131689472, null), tL_error.text);
                    return;
                }
            case 26:
                ((mh8) this.b).a.O = ((TLRPC.TL_error) this.c).text;
                return;
            case 27:
                ((p) this.b).R0(false);
                ((View) this.c).callOnClick();
                return;
            case 28:
                p pVar = (p) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                pVar.V0(true, false);
                if (tL_error2 == null) {
                    if (pVar.getParentActivity() != null) {
                        oi8 oi8Var = pVar.h0;
                        if (oi8Var != null) {
                            an.r(oi8Var);
                            pVar.h0 = null;
                        }
                        pVar.q0();
                        return;
                    }
                    return;
                } else if (tL_error2.text.startsWith("CODE_INVALID")) {
                    d14 d14Var = pVar.W;
                    try {
                        d14Var.performHapticFeedback(3, 2);
                    } catch (Exception unused2) {
                    }
                    an.F3(2.5f, d14Var, null);
                    d14 d14Var2 = pVar.W;
                    d14Var2.a.setText("");
                    d14Var2.setWillNotDraw(true);
                    return;
                } else if (tL_error2.text.startsWith("FLOOD_WAIT")) {
                    int intValue = Utilities.z(tL_error2.text).intValue();
                    if (intValue < 60) {
                        G = qo6.G(intValue, "Seconds", new Object[0]);
                    } else {
                        G = qo6.G(intValue / 60, "Minutes", new Object[0]);
                    }
                    pVar.T0(qo6.M0(2131689472, null), qo6.a0("FloodWaitTime", null, 2131750604, G));
                    return;
                } else {
                    pVar.T0(qo6.M0(2131689472, null), tL_error2.text);
                    return;
                }
            default:
                ((p) this.b).D0((TLRPC.TL_payments_validatedRequestedInfo) this.c);
                return;
        }
    }
}
