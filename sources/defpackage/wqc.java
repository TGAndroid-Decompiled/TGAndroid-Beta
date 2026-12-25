package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.WallpapersListActivity;
public final class wqc implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public wqc(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    @Override
    public final void run() {
        nzc nzcVar;
        z63 z63Var;
        qid qidVar;
        int i;
        TLRPC.WallPaperSettings wallPaperSettings;
        boolean z;
        TLRPC.WallPaperSettings wallPaperSettings2;
        TLRPC.WallPaperSettings wallPaperSettings3;
        TLRPC.Document document;
        switch (this.a) {
            case 0:
                ((TwoStepVerificationActivity) this.c).v0((byte[]) this.d, this.b);
                return;
            case 1:
                ((VideoCapturerDevice) this.c).lambda$init$4(this.b, (String) this.d);
                return;
            case 2:
                ozc ozcVar = (ozc) this.c;
                boolean z2 = this.b;
                nzc nzcVar2 = (nzc) this.d;
                try {
                    synchronized (ozcVar.e) {
                        if (ozcVar.g && z2) {
                            return;
                        }
                        while (true) {
                            synchronized (ozcVar.e) {
                                nzcVar = (nzc) ozcVar.f.poll();
                            }
                            if (nzcVar == null) {
                                nzcVar2.run();
                                return;
                            }
                            nzcVar.run();
                        }
                    }
                } catch (Exception e) {
                    ozcVar.b(e);
                    return;
                }
            case 3:
                c1d c1dVar = (c1d) this.c;
                boolean z3 = this.b;
                rqb rqbVar = c1dVar.b;
                if (rqbVar == ((rqb[]) this.d)[0]) {
                    if (z3 && (z63Var = rqbVar.f) != null && (DictationAsr.S((dt3) z63Var.b) || DictationAsr.N((dt3) rqbVar.f.b))) {
                        c1dVar.h();
                    }
                    c1dVar.a.a();
                    return;
                }
                return;
            case 4:
                k5d k5dVar = (k5d) this.c;
                boolean z4 = this.b;
                eu3 eu3Var = (eu3) this.d;
                g5d g5dVar = k5dVar.r;
                if (g5dVar != null) {
                    g5dVar.detachCurrent();
                    k5dVar.r.d(z4);
                }
                if (eu3Var != null) {
                    eu3Var.run();
                    return;
                }
                return;
            case 5:
                ((VoIPService) this.c).lambda$startConferenceGroupCall$55((ArrayList) this.d, this.b);
                return;
            default:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) this.c;
                TLObject tLObject = (TLObject) this.d;
                boolean z5 = this.b;
                ArrayList arrayList = wallpapersListActivity.b0;
                HashMap hashMap = wallpapersListActivity.c0;
                boolean z6 = wallpapersListActivity.r;
                HashMap hashMap2 = wallpapersListActivity.h0;
                ArrayList arrayList2 = wallpapersListActivity.e0;
                if (tLObject instanceof TL_account.TL_wallPapers) {
                    TL_account.TL_wallPapers tL_wallPapers = (TL_account.TL_wallPapers) tLObject;
                    wallpapersListActivity.g0.clear();
                    hashMap2.clear();
                    char c = 2;
                    boolean z7 = true;
                    if (!z6 && !z6) {
                        arrayList2.clear();
                        hashMap.clear();
                        arrayList.clear();
                        arrayList.addAll(tL_wallPapers.wallpapers);
                        arrayList2.addAll(wallpapersListActivity.f0);
                    }
                    int size = tL_wallPapers.wallpapers.size();
                    int i2 = 0;
                    while (i2 < size) {
                        TLRPC.WallPaper wallPaper = tL_wallPapers.wallpapers.get(i2);
                        if (!"fqv01SQemVIBAAAApND8LDRUhRU".equals(wallPaper.slug)) {
                            if ((wallPaper instanceof TLRPC.TL_wallPaper) && !(wallPaper.document instanceof TLRPC.TL_documentEmpty)) {
                                hashMap.put(wallPaper.slug, wallPaper);
                                if (wallPaper.pattern && (document = wallPaper.document) != null && !hashMap2.containsKey(Long.valueOf(document.id))) {
                                    wallpapersListActivity.g0.add(wallPaper);
                                    hashMap2.put(Long.valueOf(wallPaper.document.id), wallPaper);
                                }
                                if (z6 != z7 && ((!(z = wallPaper.pattern) || ((wallPaperSettings3 = wallPaper.settings) != null && wallPaperSettings3.background_color != 0)) && ((z6 != c || z) && (d7c.I.o() || (wallPaperSettings2 = wallPaper.settings) == null || wallPaperSettings2.intensity >= 0)))) {
                                    arrayList2.add(wallPaper);
                                }
                            } else if (wallPaper.settings.background_color != 0 && (d7c.I.o() || (wallPaperSettings = wallPaper.settings) == null || wallPaperSettings.intensity >= 0)) {
                                TLRPC.WallPaperSettings wallPaperSettings4 = wallPaper.settings;
                                int i3 = wallPaperSettings4.second_background_color;
                                if (i3 != 0 && (i = wallPaperSettings4.third_background_color) != 0) {
                                    qidVar = new qid(wallPaperSettings4.background_color, i3, i, wallPaperSettings4.fourth_background_color, null);
                                } else {
                                    qidVar = new qid(wallPaperSettings4.background_color, i3, wallPaperSettings4.rotation, null);
                                }
                                qidVar.a = wallPaper.slug;
                                qidVar.h = wallPaperSettings4.intensity / 100.0f;
                                qidVar.f = cn.u1(wallPaperSettings4.rotation, false);
                                qidVar.k = wallPaper;
                                arrayList2.add(qidVar);
                            }
                        }
                        i2++;
                        c = 2;
                        z7 = true;
                    }
                    wallpapersListActivity.J0();
                    wallpapersListActivity.getMessagesStorage().t1(1, tL_wallPapers.wallpapers);
                }
                ef efVar = wallpapersListActivity.P;
                if (efVar != null) {
                    efVar.dismiss();
                    if (!z5) {
                        wallpapersListActivity.J.E0(0);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public wqc(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
