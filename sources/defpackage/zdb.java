package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class zdb implements RequestDelegate {
    public final byte a;
    public final ceb b;

    public zdb(ceb cebVar, byte b) {
        this.a = b;
        this.b = cebVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bg7 bg7Var;
        int i;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        boolean z3;
        int i4;
        int i5;
        ArrayList arrayList;
        int i6;
        switch (this.a) {
            case 0:
                ceb cebVar = this.b;
                long j = cebVar.N;
                String str = cebVar.f;
                boolean z4 = cebVar.b;
                kgb kgbVar = cebVar.c;
                int i7 = cebVar.Q.a;
                aib aibVar = null;
                if (tLObject instanceof ezc) {
                    cebVar.M = false;
                    ezc ezcVar = (ezc) tLObject;
                    if (kgbVar.b0) {
                        gj7.w1(i7).f4(ezcVar, false);
                        nm.h3(new aeb(cebVar, (byte) 1));
                        return;
                    }
                    int i8 = 0;
                    int i9 = 0;
                    TL_stories.StoryItem storyItem = null;
                    while (i8 < ezcVar.updates.size()) {
                        if (ezcVar.updates.get(i8) instanceof lyc) {
                            TL_stories.StoryItem storyItem2 = ((lyc) ezcVar.updates.get(i8)).story;
                            storyItem2.attachPath = cebVar.e;
                            storyItem2.firstFramePath = str;
                            storyItem2.justUploaded = !z4;
                            int i10 = storyItem2.id;
                            if (storyItem == null) {
                                storyItem = storyItem2;
                            } else {
                                storyItem.media = storyItem2.media;
                            }
                            i9 = i10;
                        }
                        if (ezcVar.updates.get(i8) instanceof myc) {
                            myc mycVar = (myc) ezcVar.updates.get(i8);
                            if (storyItem == null) {
                                storyItem = new TL_stories.TL_storyItem();
                                int currentTime = ConnectionsManager.getInstance(i7).getCurrentTime();
                                storyItem.date = currentTime;
                                int i11 = kgbVar.I0;
                                if (i11 == Integer.MAX_VALUE) {
                                    i11 = 86400;
                                }
                                storyItem.expire_date = currentTime + i11;
                                storyItem.parsedPrivacy = aibVar;
                                ArrayList arrayList2 = kgbVar.F0;
                                ArrayList<kkc> arrayList3 = new ArrayList<>();
                                int i12 = 0;
                                while (i12 < arrayList2.size()) {
                                    h6c h6cVar = (h6c) arrayList2.get(i12);
                                    int i13 = i8;
                                    if (h6cVar != null) {
                                        if (h6cVar instanceof i6c) {
                                            arrayList3.add(new TLObject());
                                        } else if (h6cVar instanceof l6c) {
                                            arrayList3.add(new TLObject());
                                        } else if (h6cVar instanceof m6c) {
                                            arrayList3.add(new TLObject());
                                        } else {
                                            if (h6cVar instanceof p6c) {
                                                p6c p6cVar = (p6c) h6cVar;
                                                wkc wkcVar = new wkc();
                                                z3 = z4;
                                                i4 = i9;
                                                int i14 = 0;
                                                while (i14 < p6cVar.users.size()) {
                                                    i14 = fhg.f(i14, 1, p6cVar.users.get(i14).user_id, wkcVar.users);
                                                    i7 = i7;
                                                    arrayList2 = arrayList2;
                                                    i12 = i12;
                                                }
                                                i5 = i7;
                                                arrayList = arrayList2;
                                                i6 = i12;
                                                arrayList3.add(wkcVar);
                                            } else {
                                                z3 = z4;
                                                i4 = i9;
                                                i5 = i7;
                                                arrayList = arrayList2;
                                                i6 = i12;
                                                if (h6cVar instanceof n6c) {
                                                    n6c n6cVar = (n6c) h6cVar;
                                                    rkc rkcVar = new rkc();
                                                    for (int i15 = 0; i15 < n6cVar.users.size(); i15 = fhg.f(i15, 1, n6cVar.users.get(i15).user_id, rkcVar.users)) {
                                                    }
                                                    arrayList3.add(rkcVar);
                                                }
                                            }
                                            i12 = i6 + 1;
                                            i8 = i13;
                                            z4 = z3;
                                            i9 = i4;
                                            i7 = i5;
                                            arrayList2 = arrayList;
                                        }
                                    }
                                    z3 = z4;
                                    i4 = i9;
                                    i5 = i7;
                                    arrayList = arrayList2;
                                    i6 = i12;
                                    i12 = i6 + 1;
                                    i8 = i13;
                                    z4 = z3;
                                    i9 = i4;
                                    i7 = i5;
                                    arrayList2 = arrayList;
                                }
                                i = i8;
                                z = z4;
                                i2 = i9;
                                i3 = i7;
                                storyItem.privacy = arrayList3;
                                if (kgbVar.I0 == Integer.MAX_VALUE) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                storyItem.pinned = z2;
                                storyItem.dialogId = b6f.h(i3).n;
                                storyItem.attachPath = cebVar.e;
                                storyItem.firstFramePath = str;
                                storyItem.id = mycVar.id;
                                storyItem.justUploaded = !z;
                                i8 = i + 1;
                                z4 = z;
                                i9 = i2;
                                i7 = i3;
                                aibVar = null;
                            }
                        }
                        i = i8;
                        z = z4;
                        i2 = i9;
                        i3 = i7;
                        i8 = i + 1;
                        z4 = z;
                        i9 = i2;
                        i7 = i3;
                        aibVar = null;
                    }
                    boolean z5 = z4;
                    int i16 = i7;
                    if (cebVar.w) {
                        dae daeVar = new dae();
                        daeVar.peer = gj7.w1(i16).n1(j);
                        daeVar.id.add(Integer.valueOf(i9));
                        ConnectionsManager.getInstance(i16).sendRequest(daeVar, new zdb(cebVar, (byte) 1));
                    } else {
                        if ((i9 == 0 || z5) && storyItem != null) {
                            ?? tLObject2 = new TLObject();
                            tLObject2.peer = gj7.w1(i16).C1(j);
                            tLObject2.story = storyItem;
                            nm.h3(new r0b(cebVar, (Object) tLObject2, (byte) 25));
                        }
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        if (messageMedia != null && storyItem.attachPath != null) {
                            if (messageMedia.document != null) {
                                og4.I(i16).h0(storyItem.attachPath, storyItem.media.document);
                            } else {
                                TLRPC.Photo photo = messageMedia.photo;
                                if (photo != null) {
                                    og4.I(i16).h0(storyItem.attachPath, og4.y(photo.sizes, Integer.MAX_VALUE, false, null, false));
                                }
                            }
                        }
                        nm.h3(new eoa(cebVar, j, storyItem, (byte) 6));
                        gj7.w1(i16).e4(ezcVar.updates, ezcVar.users, ezcVar.chats, false, ezcVar.date);
                    }
                } else if (tLObject instanceof mrb) {
                    cebVar.P = (mrb) tLObject;
                } else if (tL_error != null && qh4.r(tL_error.text) && kgbVar.c0 != null && (bg7Var = kgbVar.d0) != null) {
                    bg7Var.a(new beb(cebVar, (byte) 0));
                    kgbVar.d0 = null;
                    return;
                } else if (tL_error != null && !z4) {
                    nm.h3(new r0b(cebVar, tL_error, (byte) 26));
                }
                nm.h3(new aeb(cebVar, (byte) 1));
                return;
            default:
                nm.h3(new gdb(this.b.Q, (byte) 2));
                return;
        }
    }
}
