package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
public final class yd7 implements RequestDelegate {
    public final byte a = 2;
    public final Object b;
    public final String c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public yd7(zg7 zg7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = zg7Var;
        this.d = j;
        this.c = str;
        this.e = runnable;
        this.g = eVar;
        this.h = tL_channels_updateUsername;
        this.f = runnable2;
    }

    @Override
    public final void run(final TLObject tLObject, final TLRPC.TL_error tL_error) {
        TLRPC.Photo photo;
        TLRPC.VideoSize videoSize;
        TLRPC.Photo photo2;
        String str;
        byte b = this.a;
        Object obj = this.h;
        Object obj2 = this.g;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                zg7 zg7Var = (zg7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    ol.d3(new pe7((Object) zg7Var, tL_error, (Object) eVar, (Object) tL_channels_updateUsername, (Object) runnable2, (byte) 1));
                    return;
                } else {
                    ol.d3(new fe7(zg7Var, this.d, this.c, runnable, (byte) 17));
                    return;
                }
            case 1:
                zg7 zg7Var2 = (zg7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                vl4 vl4Var = (vl4) obj;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    if (tL_inputChatPhoto == null) {
                        int size = updates.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                TLRPC.Update update = updates.updates.get(i);
                                if (update instanceof TL_update.TL_updateNewChannelMessage) {
                                    TLRPC.MessageAction messageAction = ((TL_update.TL_updateNewChannelMessage) update).message.action;
                                    if (messageAction instanceof TLRPC.TL_messageActionChatEditPhoto) {
                                        photo = messageAction.photo;
                                        if (photo instanceof TLRPC.TL_photo) {
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                } else {
                                    if (update instanceof TL_update.TL_updateNewMessage) {
                                        TLRPC.MessageAction messageAction2 = ((TL_update.TL_updateNewMessage) update).message.action;
                                        if (messageAction2 instanceof TLRPC.TL_messageActionChatEditPhoto) {
                                            photo = messageAction2.photo;
                                            if (!(photo instanceof TLRPC.TL_photo)) {
                                            }
                                        } else {
                                            continue;
                                        }
                                    } else {
                                        continue;
                                    }
                                    i++;
                                }
                            } else {
                                photo = null;
                            }
                        }
                        if (photo != null) {
                            TLRPC.PhotoSize x = qe4.x(photo.sizes, 150, false, null, false);
                            if (photo.video_sizes.isEmpty()) {
                                videoSize = null;
                            } else {
                                videoSize = photo.video_sizes.get(0);
                            }
                            if (x != null && fileLocation != null) {
                                zg7Var2.getFileLoader().getClass();
                                File L = qe4.L(x, null, true, true);
                                zg7Var2.getFileLoader().getClass();
                                qe4.L(fileLocation, null, true, true).renameTo(L);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String l = dn9.l(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(x.location.volume_id);
                                sb2.append("_");
                                String l2 = dn9.l(sb2, x.location.local_id, "@50_50");
                                photo2 = photo;
                                cr5.z().O(l, l2, dr5.i(x, photo2), true);
                            } else {
                                photo2 = photo;
                            }
                            TLRPC.PhotoSize x2 = qe4.x(photo2.sizes, 800, false, null, false);
                            if (x2 != null && fileLocation2 != null) {
                                zg7Var2.getFileLoader().getClass();
                                File L2 = qe4.L(x2, null, true, true);
                                zg7Var2.getFileLoader().getClass();
                                qe4.L(fileLocation2, null, true, true).renameTo(L2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                zg7Var2.getFileLoader().getClass();
                                new File(str).renameTo(qe4.L(videoSize, "mp4", true, true));
                            }
                            zg7Var2.U0(-this.d);
                        }
                    }
                    zg7Var2.X3(updates, false);
                    ol.d3(new mr6(zg7Var2, vl4Var, (byte) 28));
                    return;
                }
                return;
            case 2:
                final q0b q0bVar = (q0b) obj5;
                final pd pdVar = (pd) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.wxa.run():void");
                    }
                });
                return;
            default:
                final zac zacVar = (zac) obj5;
                final t87 t87Var = (t87) obj4;
                final t21 t21Var = (t21) obj3;
                final pf8 pf8Var = (pf8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                zacVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (z) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        ol.d3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r8;
                                long j3 = j2;
                                pf8 pf8Var2 = pf8Var;
                                t21 t21Var2 = t21Var;
                                String str6 = str5;
                                t87 t87Var2 = t87Var;
                                zac zacVar2 = zacVar;
                                zacVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        TLRPC.Message message = t87Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        zacVar2.getMessagesStorage().Z1(t21Var2.a, t87Var2.k);
                                        zacVar2.M.remove(t21Var2);
                                        ol.e3(pf8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                    default:
                                        TLRPC.Message message2 = t87Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        zacVar2.getMessagesStorage().Z1(t21Var2.a, t87Var2.k);
                                        zacVar2.M.remove(t21Var2);
                                        ol.e3(pf8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        ol.d3(new cj3(zacVar, t87Var, str5, tL_textWithEntities, arrayList.get(0), t21Var, pf8Var, j2));
                        return;
                    }
                }
                ol.d3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        long j3 = j2;
                        pf8 pf8Var2 = pf8Var;
                        t21 t21Var2 = t21Var;
                        String str6 = str5;
                        t87 t87Var2 = t87Var;
                        zac zacVar2 = zacVar;
                        zacVar2.getClass();
                        switch (b2) {
                            case 0:
                                TLRPC.Message message = t87Var2.k;
                                message.translatedToLanguage = str6;
                                message.translatedText = null;
                                zacVar2.getMessagesStorage().Z1(t21Var2.a, t87Var2.k);
                                zacVar2.M.remove(t21Var2);
                                ol.e3(pf8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                            default:
                                TLRPC.Message message2 = t87Var2.k;
                                message2.translatedToLanguage = str6;
                                message2.translatedText = null;
                                zacVar2.getMessagesStorage().Z1(t21Var2.a, t87Var2.k);
                                zacVar2.M.remove(t21Var2);
                                ol.e3(pf8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public yd7(zg7 zg7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, vl4 vl4Var) {
        this.b = zg7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = vl4Var;
    }

    public yd7(q0b q0bVar, pd pdVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = q0bVar;
        this.e = pdVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public yd7(zac zacVar, t87 t87Var, String str, t21 t21Var, pf8 pf8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = zacVar;
        this.e = t87Var;
        this.c = str;
        this.f = t21Var;
        this.g = pf8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
