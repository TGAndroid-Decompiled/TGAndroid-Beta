package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
public final class zb7 implements RequestDelegate {
    public final byte a = 3;
    public final Object b;
    public final String c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public zb7(ye7 ye7Var, long j, String str, Runnable runnable, e eVar, TLRPC.TL_channels_updateUsername tL_channels_updateUsername, Runnable runnable2) {
        this.b = ye7Var;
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
                ye7 ye7Var = (ye7) obj5;
                Runnable runnable = (Runnable) obj4;
                e eVar = (e) obj2;
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = (TLRPC.TL_channels_updateUsername) obj;
                Runnable runnable2 = (Runnable) obj3;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) && (tL_error == null || !"USERNAME_NOT_MODIFIED".equals(tL_error.text))) {
                    hm.c3(new pc7((Object) ye7Var, tL_error, (Object) eVar, (Object) tL_channels_updateUsername, (Object) runnable2, (byte) 1));
                    return;
                } else {
                    hm.c3(new gc7(ye7Var, this.d, this.c, runnable, (byte) 17));
                    return;
                }
            case 1:
                ye7 ye7Var2 = (ye7) obj5;
                TLRPC.TL_inputChatPhoto tL_inputChatPhoto = (TLRPC.TL_inputChatPhoto) obj4;
                TLRPC.FileLocation fileLocation = (TLRPC.FileLocation) obj3;
                TLRPC.FileLocation fileLocation2 = (TLRPC.FileLocation) obj2;
                na5 na5Var = (na5) obj;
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
                            TLRPC.PhotoSize w = ad4.w(photo.sizes, 150, false, null, false);
                            if (photo.video_sizes.isEmpty()) {
                                videoSize = null;
                            } else {
                                videoSize = photo.video_sizes.get(0);
                            }
                            if (w != null && fileLocation != null) {
                                ye7Var2.getFileLoader().getClass();
                                File J = ad4.J(w, null, true, true);
                                ye7Var2.getFileLoader().getClass();
                                ad4.J(fileLocation, null, true, true).renameTo(J);
                                StringBuilder sb = new StringBuilder();
                                sb.append(fileLocation.volume_id);
                                sb.append("_");
                                String l = mk9.l(sb, fileLocation.local_id, "@50_50");
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(w.location.volume_id);
                                sb2.append("_");
                                String l2 = mk9.l(sb2, w.location.local_id, "@50_50");
                                photo2 = photo;
                                dp5.z().N(l, l2, ep5.i(w, photo2), true);
                            } else {
                                photo2 = photo;
                            }
                            TLRPC.PhotoSize w2 = ad4.w(photo2.sizes, 800, false, null, false);
                            if (w2 != null && fileLocation2 != null) {
                                ye7Var2.getFileLoader().getClass();
                                File J2 = ad4.J(w2, null, true, true);
                                ye7Var2.getFileLoader().getClass();
                                ad4.J(fileLocation2, null, true, true).renameTo(J2);
                            }
                            if (videoSize != null && (str = this.c) != null) {
                                ye7Var2.getFileLoader().getClass();
                                new File(str).renameTo(ad4.J(videoSize, "mp4", true, true));
                            }
                            ye7Var2.V0(-this.d);
                        }
                    }
                    ye7Var2.Z3(updates, false);
                    hm.c3(new mp6(ye7Var2, na5Var, (byte) 29));
                    return;
                }
                return;
            case 2:
                final sxa sxaVar = (sxa) obj5;
                final ie ieVar = (ie) obj4;
                final TLRPC.Document document = (TLRPC.Document) obj3;
                final String str2 = (String) obj2;
                final String str3 = (String) obj;
                final String str4 = this.c;
                final long j = this.d;
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.ava.run():void");
                    }
                });
                return;
            default:
                final b8c b8cVar = (b8c) obj5;
                final s67 s67Var = (s67) obj4;
                final v21 v21Var = (v21) obj3;
                final wc8 wc8Var = (wc8) obj2;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                b8cVar.getClass();
                boolean z = tLObject instanceof TLRPC.TL_messages_translateResult;
                final String str5 = this.c;
                final long j2 = this.d;
                if (z) {
                    ArrayList<TLRPC.TL_textWithEntities> arrayList = ((TLRPC.TL_messages_translateResult) tLObject).result;
                    if (arrayList.size() <= 0) {
                        hm.c3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b2 = r8;
                                long j3 = j2;
                                wc8 wc8Var2 = wc8Var;
                                v21 v21Var2 = v21Var;
                                String str6 = str5;
                                s67 s67Var2 = s67Var;
                                b8c b8cVar2 = b8cVar;
                                b8cVar2.getClass();
                                switch (b2) {
                                    case 0:
                                        TLRPC.Message message = s67Var2.k;
                                        message.translatedToLanguage = str6;
                                        message.translatedText = null;
                                        b8cVar2.getMessagesStorage().Z1(v21Var2.a, s67Var2.k);
                                        b8cVar2.M.remove(v21Var2);
                                        hm.d3(wc8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                    default:
                                        TLRPC.Message message2 = s67Var2.k;
                                        message2.translatedToLanguage = str6;
                                        message2.translatedText = null;
                                        b8cVar2.getMessagesStorage().Z1(v21Var2.a, s67Var2.k);
                                        b8cVar2.M.remove(v21Var2);
                                        hm.d3(wc8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                        return;
                                }
                            }
                        });
                        return;
                    } else {
                        hm.c3(new mi3(b8cVar, s67Var, str5, tL_textWithEntities, arrayList.get(0), v21Var, wc8Var, j2));
                        return;
                    }
                }
                hm.c3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r8;
                        long j3 = j2;
                        wc8 wc8Var2 = wc8Var;
                        v21 v21Var2 = v21Var;
                        String str6 = str5;
                        s67 s67Var2 = s67Var;
                        b8c b8cVar2 = b8cVar;
                        b8cVar2.getClass();
                        switch (b2) {
                            case 0:
                                TLRPC.Message message = s67Var2.k;
                                message.translatedToLanguage = str6;
                                message.translatedText = null;
                                b8cVar2.getMessagesStorage().Z1(v21Var2.a, s67Var2.k);
                                b8cVar2.M.remove(v21Var2);
                                hm.d3(wc8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                            default:
                                TLRPC.Message message2 = s67Var2.k;
                                message2.translatedToLanguage = str6;
                                message2.translatedText = null;
                                b8cVar2.getMessagesStorage().Z1(v21Var2.a, s67Var2.k);
                                b8cVar2.M.remove(v21Var2);
                                hm.d3(wc8Var2, Math.max(0L, 400 - (System.currentTimeMillis() - j3)));
                                return;
                        }
                    }
                });
                return;
        }
    }

    public zb7(ye7 ye7Var, TLRPC.TL_inputChatPhoto tL_inputChatPhoto, TLRPC.FileLocation fileLocation, TLRPC.FileLocation fileLocation2, String str, long j, na5 na5Var) {
        this.b = ye7Var;
        this.e = tL_inputChatPhoto;
        this.f = fileLocation;
        this.g = fileLocation2;
        this.c = str;
        this.d = j;
        this.h = na5Var;
    }

    public zb7(sxa sxaVar, ie ieVar, TLRPC.Document document, String str, String str2, String str3, long j) {
        this.b = sxaVar;
        this.e = ieVar;
        this.f = document;
        this.c = str;
        this.g = str2;
        this.h = str3;
        this.d = j;
    }

    public zb7(b8c b8cVar, s67 s67Var, String str, v21 v21Var, wc8 wc8Var, long j, TLRPC.TL_textWithEntities tL_textWithEntities) {
        this.b = b8cVar;
        this.e = s67Var;
        this.c = str;
        this.f = v21Var;
        this.g = wc8Var;
        this.d = j;
        this.h = tL_textWithEntities;
    }
}
