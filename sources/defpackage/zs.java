package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.PushListenerController;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.SurfaceViewRenderer;
public final class zs implements Runnable {
    public final byte a;
    public final int b;
    public final int c;
    public final Object d;

    public zs(u74 u74Var, SurfaceTexture surfaceTexture, int i, int i2) {
        this.a = (byte) 8;
        this.d = u74Var;
        this.b = i;
        this.c = i2;
    }

    @Override
    public final void run() {
        int i;
        okc okcVar;
        byte b = this.a;
        int i2 = 2;
        int i3 = 0;
        int i4 = this.c;
        int i5 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                yv0 yv0Var = (yv0) obj;
                while (i3 < i5 - i4) {
                    yv0Var.goBack();
                    i3++;
                }
                return;
            case 1:
                Bundle bundle = new Bundle();
                bundle.putLong("user_id", bgc.h(i5).e());
                bundle.putInt("message_id", i4);
                ((e) obj).presentFragment(new ov1(bundle));
                return;
            case 2:
                ((ScrollView) obj).scrollTo(0, Math.max(0, (gl.M(44.0f) * i5) - (i4 / 2)));
                return;
            case 3:
                qd2 qd2Var = (qd2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences = fg7.s1(i4).X3;
                    sharedPreferences.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences.getInt("last_selected_mute_until_time", 0)).apply();
                }
                qd2Var.r(i5);
                return;
            case 4:
                jd2 jd2Var = (jd2) obj;
                if (i5 != 0) {
                    SharedPreferences sharedPreferences2 = fg7.s1(i4).X3;
                    sharedPreferences2.edit().putInt("last_selected_mute_until_time", i5).putInt("last_selected_mute_until_time2", sharedPreferences2.getInt("last_selected_mute_until_time", 0)).apply();
                }
                jd2Var.a(Integer.valueOf(i5));
                return;
            case 5:
                ((ConnectionsManager) obj).lambda$discardConnection$0(i5, i4);
                return;
            case 6:
                wm3 wm3Var = (wm3) obj;
                try {
                    SQLiteCursor queryFinalized = vi7.a0(i5).b.queryFinalized("SELECT did, date FROM search_recent WHERE 1", new Object[0]);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    gl6 gl6Var = new gl6();
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (bh3.B(longValue)) {
                            if (i4 == 0 || i4 == 3) {
                                int i6 = (int) (4294967295L & longValue);
                                if (!arrayList3.contains(Integer.valueOf(i6))) {
                                    arrayList3.add(Integer.valueOf(i6));
                                    i = i2;
                                    ?? obj2 = new Object();
                                    obj2.c = longValue;
                                    obj2.b = queryFinalized.intValue(1);
                                    arrayList4.add(obj2);
                                    gl6Var.k(obj2.c, obj2);
                                }
                            }
                            i = i2;
                        } else if (bh3.D(longValue)) {
                            if (i4 != i2 && !arrayList.contains(Long.valueOf(longValue))) {
                                arrayList.add(Long.valueOf(longValue));
                                i = i2;
                                ?? obj22 = new Object();
                                obj22.c = longValue;
                                obj22.b = queryFinalized.intValue(1);
                                arrayList4.add(obj22);
                                gl6Var.k(obj22.c, obj22);
                            }
                            i = i2;
                        } else {
                            long j = -longValue;
                            i = i2;
                            if (!arrayList2.contains(Long.valueOf(j))) {
                                arrayList2.add(Long.valueOf(j));
                                ?? obj222 = new Object();
                                obj222.c = longValue;
                                obj222.b = queryFinalized.intValue(1);
                                arrayList4.add(obj222);
                                gl6Var.k(obj222.c, obj222);
                            }
                        }
                        i2 = i;
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList5 = new ArrayList();
                    if (!arrayList3.isEmpty()) {
                        ArrayList arrayList6 = new ArrayList();
                        vi7.a0(i5).V(TextUtils.join(",", arrayList3), arrayList6, arrayList);
                        for (int i7 = 0; i7 < arrayList6.size(); i7++) {
                            xm3 xm3Var = (xm3) gl6Var.f(bh3.E(((TLRPC.EncryptedChat) arrayList6.get(i7)).id));
                            if (xm3Var != null) {
                                xm3Var.a = (TLObject) arrayList6.get(i7);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ArrayList arrayList7 = new ArrayList();
                        vi7.a0(i5).R(TextUtils.join(",", arrayList2), arrayList7);
                        for (int i8 = 0; i8 < arrayList7.size(); i8++) {
                            TLRPC.Chat chat = (TLRPC.Chat) arrayList7.get(i8);
                            long j2 = -chat.id;
                            if (chat.migrated_to != null) {
                                xm3 xm3Var2 = (xm3) gl6Var.f(j2);
                                gl6Var.l(j2);
                                if (xm3Var2 != null) {
                                    arrayList4.remove(xm3Var2);
                                }
                            } else {
                                xm3 xm3Var3 = (xm3) gl6Var.f(j2);
                                if (xm3Var3 != null) {
                                    xm3Var3.a = chat;
                                }
                            }
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        vi7.a0(i5).m0(arrayList, arrayList5, false);
                        while (i3 < arrayList5.size()) {
                            TLRPC.User user = (TLRPC.User) arrayList5.get(i3);
                            xm3 xm3Var4 = (xm3) gl6Var.f(user.id);
                            if (xm3Var4 != null) {
                                xm3Var4.a = user;
                            }
                            i3++;
                        }
                    }
                    Collections.sort(arrayList4, new i13((byte) 13));
                    gl.d3(new kw2(wm3Var, arrayList4, gl6Var, (byte) 8));
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 7:
                z74 z74Var = (z74) obj;
                z74Var.m.e(24, new xl0(i5, i4, (byte) 2));
                z74Var.m1(2, 14, new qra(i5, i4));
                return;
            case 8:
                ((u74) obj).a.f1(i5, i4);
                return;
            case 9:
                kd6 kd6Var = (kd6) obj;
                if (kd6Var.d != i5 || kd6Var.e != i4) {
                    kd6Var.d = i5;
                    kd6Var.e = i4;
                    kd6Var.requestLayout();
                    ((ed6) kd6Var.a.b).n = 0L;
                    return;
                }
                return;
            case 10:
                MediaController mediaController = (MediaController) ((dd) obj).c;
                if (i5 == mediaController.l0 && i4 == 4 && (okcVar = mediaController.k0) != null) {
                    try {
                        okcVar.l0();
                        mediaController.k0 = null;
                        return;
                    } catch (Exception e2) {
                        ae4.g(e2, true);
                        return;
                    }
                }
                return;
            case 11:
                ((ov6) obj).Z[i5] = i4;
                return;
            case 12:
                w87 w87Var = (w87) ((eu) obj).g3;
                View b2 = w87Var.b();
                eu euVar = w87Var.f;
                if (b2 != null) {
                    int top = b2.getTop() + i5;
                    int top2 = b2.getTop() + i4;
                    int i9 = top2 - top;
                    int paddingTop = euVar.getPaddingTop();
                    int height = euVar.getHeight() - euVar.getPaddingBottom();
                    if (i9 <= height - paddingTop) {
                        top = (top + top2) / 2;
                        paddingTop = (paddingTop + height) / 2;
                    }
                    int i10 = top - paddingTop;
                    if (i10 < 0) {
                        euVar.scrollBy(0, i10);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                PushListenerController.lambda$sendRegistrationToServer$0(i5, i4, (String) obj);
                return;
            case 14:
                ((SurfaceTextureHelper) obj).lambda$setTextureSize$2(i5, i4);
                return;
            case 15:
                SurfaceViewRenderer.a((SurfaceViewRenderer) obj, i5, i4);
                return;
            case 16:
                esb esbVar = (esb) obj;
                esbVar.J = null;
                esbVar.e = i5;
                esbVar.f = i4;
                esbVar.g();
                esbVar.requestLayout();
                return;
            case 17:
                VoIPGroupNotification.d((Context) obj, i5, i4);
                return;
            default:
                ((VoIPService) obj).lambda$initiateActualEncryptedCall$83(i5, i4);
                return;
        }
    }

    public zs(int i, int i2, Object obj, byte b) {
        this.a = b;
        this.b = i;
        this.c = i2;
        this.d = obj;
    }

    public zs(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }
}
