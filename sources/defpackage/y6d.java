package defpackage;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.WallpapersListActivity;
public final class y6d implements vd, im3 {
    public final z6d a;

    public y6d(z6d z6dVar) {
        this.a = z6dVar;
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final void o(de deVar, int i) {
        cva cvaVar;
        cva cvaVar2;
        int i2;
        String str;
        z6d z6dVar = this.a;
        WallpapersListActivity wallpapersListActivity = z6dVar.a;
        Activity parentActivity = wallpapersListActivity.getParentActivity();
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        de deVar2 = new de(3, null, parentActivity);
        wallpapersListActivity.M = deVar2;
        deVar2.j0 = false;
        deVar2.show();
        int[] iArr = {0};
        for (int i3 = 0; i3 < longSparseArray.size(); i3++) {
            Object valueAt = longSparseArray.valueAt(i3);
            if (valueAt instanceof b7d) {
                b7d b7dVar = (b7d) valueAt;
                TLRPC.WallPaper wallPaper = b7dVar.k;
                if (wallPaper != null && wallPaper.id < 0) {
                    am7 messagesStorage = wallpapersListActivity.getMessagesStorage();
                    messagesStorage.a.b(new cl7(messagesStorage, b7dVar.k.id, (byte) 3));
                    wallpapersListActivity.c0.remove(b7dVar);
                    wallpapersListActivity.a0.remove(b7dVar.a());
                } else {
                    valueAt = wallPaper;
                }
            }
            if (valueAt instanceof TLRPC.WallPaper) {
                iArr[0] = iArr[0] + 1;
                TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) valueAt;
                TL_account.saveWallPaper savewallpaper = new TL_account.saveWallPaper();
                savewallpaper.settings = new TLRPC.TL_wallPaperSettings();
                savewallpaper.unsave = true;
                if (valueAt instanceof TLRPC.TL_wallPaperNoFile) {
                    TLRPC.TL_inputWallPaperNoFile tL_inputWallPaperNoFile = new TLRPC.TL_inputWallPaperNoFile();
                    tL_inputWallPaperNoFile.id = wallPaper2.id;
                    savewallpaper.wallpaper = tL_inputWallPaperNoFile;
                } else {
                    TLRPC.TL_inputWallPaper tL_inputWallPaper = new TLRPC.TL_inputWallPaper();
                    tL_inputWallPaper.id = wallPaper2.id;
                    tL_inputWallPaper.access_hash = wallPaper2.access_hash;
                    savewallpaper.wallpaper = tL_inputWallPaper;
                }
                String str2 = wallPaper2.slug;
                if (str2 != null && str2.equals(wallpapersListActivity.P)) {
                    if (eyb.e1()) {
                        str = "t";
                    } else {
                        str = "d";
                    }
                    wallpapersListActivity.P = str;
                    eyb.I.v(null);
                    eyb.s1(true);
                }
                i2 = ((e) wallpapersListActivity).currentAccount;
                ConnectionsManager.getInstance(i2).sendRequest(savewallpaper, new u2b(z6dVar, iArr, (byte) 27));
            }
        }
        if (iArr[0] == 0) {
            wallpapersListActivity.F0(true);
        }
        longSparseArray.clear();
        cvaVar = ((e) wallpapersListActivity).simpleActionBar;
        cvaVar.L();
        cvaVar2 = ((e) wallpapersListActivity).simpleActionBar;
        cvaVar2.x(true);
    }

    @Override
    public final boolean r(om3 om3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, bac bacVar) {
        cva cvaVar;
        cva cvaVar2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        String b;
        WallpapersListActivity wallpapersListActivity = this.a.a;
        LongSparseArray longSparseArray = wallpapersListActivity.f0;
        StringBuilder sb = new StringBuilder();
        for (int i9 = 0; i9 < longSparseArray.size(); i9++) {
            Object valueAt = longSparseArray.valueAt(i9);
            if (valueAt instanceof TLRPC.TL_wallPaper) {
                Typeface typeface = bm.a;
                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) valueAt;
                b = "https://" + mj7.s1(glc.t0).P2 + "/bg/" + tL_wallPaper.slug;
                StringBuilder sb2 = new StringBuilder();
                TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper.settings;
                if (wallPaperSettings != null) {
                    if (wallPaperSettings.blur) {
                        sb2.append("blur");
                    }
                    if (tL_wallPaper.settings.motion) {
                        if (sb2.length() > 0) {
                            sb2.append("+");
                        }
                        sb2.append("motion");
                    }
                }
                if (sb2.length() > 0) {
                    StringBuilder m = o40.m(b, "?mode=");
                    m.append(sb2.toString());
                    b = m.toString();
                }
            } else if (valueAt instanceof b7d) {
                b = ((b7d) valueAt).b();
            }
            if (!TextUtils.isEmpty(b)) {
                if (sb.length() > 0) {
                    sb.append('\n');
                }
                sb.append(b);
            }
        }
        longSparseArray.clear();
        cvaVar = ((e) wallpapersListActivity).simpleActionBar;
        cvaVar.L();
        cvaVar2 = ((e) wallpapersListActivity).simpleActionBar;
        cvaVar2.x(true);
        if (arrayList.size() <= 1) {
            long j = ((zl7) arrayList.get(0)).a;
            i5 = ((e) wallpapersListActivity).currentAccount;
            if (j != glc.h(i5).e() && charSequence == null) {
                long j2 = ((zl7) arrayList.get(0)).a;
                Bundle j3 = zu2.j("scrollToTopOnResume", true);
                if (si3.B(j2)) {
                    j3.putInt("enc_id", (int) (4294967295L & j2));
                } else {
                    if (si3.D(j2)) {
                        j3.putLong("user_id", j2);
                    } else if (si3.y(j2)) {
                        j3.putLong("chat_id", -j2);
                    }
                    i6 = ((e) wallpapersListActivity).currentAccount;
                    if (!mj7.s1(i6).C(j3, om3Var, null, null)) {
                        return true;
                    }
                }
                i7 = ((e) wallpapersListActivity).currentAccount;
                sv7.f(i7).k(sv7.s, new Object[0]);
                wallpapersListActivity.presentFragment(new gw1(j3), true);
                i8 = ((e) wallpapersListActivity).currentAccount;
                rga.B(i8).q0(pga.b(sb.toString(), j2, null, null, null, true, null, null, null, true, 0, 0, null, false));
                return true;
            }
        }
        wallpapersListActivity.J0();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            long j4 = ((zl7) arrayList.get(i10)).a;
            if (charSequence != null) {
                i4 = ((e) wallpapersListActivity).currentAccount;
                rga.B(i4).q0(pga.b(charSequence.toString(), j4, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
            if (!TextUtils.isEmpty(sb)) {
                i3 = ((e) wallpapersListActivity).currentAccount;
                rga.B(i3).q0(pga.b(sb.toString(), j4, null, null, null, true, null, null, null, true, 0, 0, null, false));
            }
        }
        om3Var.finishFragment();
        return true;
    }

    @Override
    public final boolean v(om3 om3Var) {
        return false;
    }
}
