package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.WallpapersListActivity;
public final class ymc implements Runnable {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;

    public ymc(zu7 zu7Var, Object obj, boolean z, byte b) {
        this.a = b;
        this.c = zu7Var;
        this.d = obj;
        this.b = z;
    }

    @Override
    public final void run() {
        g5d g5dVar;
        int i;
        TLRPC.WallPaperSettings wallPaperSettings;
        boolean z;
        TLRPC.WallPaperSettings wallPaperSettings2;
        TLRPC.WallPaperSettings wallPaperSettings3;
        TLRPC.Document document;
        byte b = this.a;
        boolean z2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((VideoCapturerDevice) obj2).lambda$init$4(z2, (String) obj);
                return;
            case 1:
                isc iscVar = (isc) obj2;
                wp3 wp3Var = (wp3) obj;
                esc escVar = iscVar.r;
                if (escVar != null) {
                    escVar.detachCurrent();
                    iscVar.r.d(z2);
                }
                if (wp3Var != null) {
                    wp3Var.run();
                    return;
                }
                return;
            case 2:
                ((VoIPService) obj2).lambda$startConferenceGroupCall$55((ArrayList) obj, z2);
                return;
            default:
                WallpapersListActivity wallpapersListActivity = (WallpapersListActivity) obj2;
                TLObject tLObject = (TLObject) obj;
                ArrayList arrayList = wallpapersListActivity.Y;
                HashMap hashMap = wallpapersListActivity.Z;
                boolean z3 = wallpapersListActivity.r;
                HashMap hashMap2 = wallpapersListActivity.e0;
                ArrayList arrayList2 = wallpapersListActivity.b0;
                if (tLObject instanceof TL_account.TL_wallPapers) {
                    TL_account.TL_wallPapers tL_wallPapers = (TL_account.TL_wallPapers) tLObject;
                    wallpapersListActivity.d0.clear();
                    hashMap2.clear();
                    char c = 2;
                    boolean z4 = true;
                    if (!z3 && !z3) {
                        arrayList2.clear();
                        hashMap.clear();
                        arrayList.clear();
                        arrayList.addAll(tL_wallPapers.wallpapers);
                        arrayList2.addAll(wallpapersListActivity.c0);
                    }
                    int size = tL_wallPapers.wallpapers.size();
                    int i2 = 0;
                    while (i2 < size) {
                        TLRPC.WallPaper wallPaper = tL_wallPapers.wallpapers.get(i2);
                        if (!"fqv01SQemVIBAAAApND8LDRUhRU".equals(wallPaper.slug)) {
                            if ((wallPaper instanceof TLRPC.TL_wallPaper) && !(wallPaper.document instanceof TLRPC.TL_documentEmpty)) {
                                hashMap.put(wallPaper.slug, wallPaper);
                                if (wallPaper.pattern && (document = wallPaper.document) != null && !hashMap2.containsKey(Long.valueOf(document.id))) {
                                    wallpapersListActivity.d0.add(wallPaper);
                                    hashMap2.put(Long.valueOf(wallPaper.document.id), wallPaper);
                                }
                                if (z3 != z4 && ((!(z = wallPaper.pattern) || ((wallPaperSettings3 = wallPaper.settings) != null && wallPaperSettings3.background_color != 0)) && ((z3 != c || z) && (nwb.I.o() || (wallPaperSettings2 = wallPaper.settings) == null || wallPaperSettings2.intensity >= 0)))) {
                                    arrayList2.add(wallPaper);
                                }
                            } else if (wallPaper.settings.background_color != 0 && (nwb.I.o() || (wallPaperSettings = wallPaper.settings) == null || wallPaperSettings.intensity >= 0)) {
                                TLRPC.WallPaperSettings wallPaperSettings4 = wallPaper.settings;
                                int i3 = wallPaperSettings4.second_background_color;
                                if (i3 != 0 && (i = wallPaperSettings4.third_background_color) != 0) {
                                    g5dVar = new g5d(wallPaperSettings4.background_color, i3, i, wallPaperSettings4.fourth_background_color, null);
                                } else {
                                    g5dVar = new g5d(wallPaperSettings4.background_color, i3, wallPaperSettings4.rotation, null);
                                }
                                g5dVar.a = wallPaper.slug;
                                g5dVar.h = wallPaperSettings4.intensity / 100.0f;
                                g5dVar.f = bm.t1(wallPaperSettings4.rotation, false);
                                g5dVar.k = wallPaper;
                                arrayList2.add(g5dVar);
                            }
                        }
                        i2++;
                        c = 2;
                        z4 = true;
                    }
                    wallpapersListActivity.B0();
                    wallpapersListActivity.getMessagesStorage().r1(1, tL_wallPapers.wallpapers);
                }
                de deVar = wallpapersListActivity.M;
                if (deVar != null) {
                    deVar.dismiss();
                    if (!z2) {
                        wallpapersListActivity.G.C0(0);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public ymc(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
