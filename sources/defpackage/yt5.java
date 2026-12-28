package defpackage;

import java.util.regex.Pattern;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yt5 {
    public int a;
    public byte[] b;
    public byte[] c;
    public byte[] d;
    public long e;
    public TLRPC.TL_fileLocationToBeDeprecated f;
    public String g;
    public r6a h;
    public TLRPC.Document i;
    public long j;
    public TLRPC.PhotoSize k;
    public TLRPC.Photo l;
    public byte m;
    public p5c n;
    public x7c o;
    public byte p;
    public int q;
    public long r;
    public long s;
    public long t;
    public String u;
    public zuf v;

    public static yt5 a(int i, tub tubVar) {
        TLRPC.ChatPhoto chatPhoto;
        TLRPC.FileLocation fileLocation;
        p5c p5cVar;
        if (tubVar != null && (chatPhoto = tubVar.photo) != null) {
            if (i == 2) {
                if (chatPhoto.stripped_thumb != null) {
                    ?? obj = new Object();
                    TLRPC.TL_photoStrippedSize tL_photoStrippedSize = new TLRPC.TL_photoStrippedSize();
                    obj.k = tL_photoStrippedSize;
                    tL_photoStrippedSize.type = "s";
                    tL_photoStrippedSize.bytes = tubVar.photo.stripped_thumb;
                    return obj;
                }
                return null;
            }
            if (i == 0) {
                fileLocation = chatPhoto.photo_big;
            } else {
                fileLocation = chatPhoto.photo_small;
            }
            TLRPC.FileLocation fileLocation2 = fileLocation;
            if (fileLocation2 != null) {
                if (pe2.T(tubVar)) {
                    if (tubVar.access_hash != 0) {
                        ?? tLObject = new TLObject();
                        tLObject.channel_id = tubVar.id;
                        tLObject.access_hash = tubVar.access_hash;
                        p5cVar = tLObject;
                    } else {
                        return null;
                    }
                } else {
                    ?? tLObject2 = new TLObject();
                    tLObject2.chat_id = tubVar.id;
                    p5cVar = tLObject2;
                }
                p5c p5cVar2 = p5cVar;
                int i2 = tubVar.photo.dc_id;
                if (i2 == 0) {
                    i2 = fileLocation2.dc_id;
                }
                yt5 h = h(fileLocation2, 0, null, null, p5cVar2, i, i2, null, null);
                h.s = tubVar.photo.photo_id;
                return h;
            }
            return null;
        }
        return null;
    }

    public static yt5 b(TLRPC.Document document) {
        if (document == null) {
            return null;
        }
        ?? obj = new Object();
        obj.i = document;
        obj.c = document.key;
        obj.d = document.iv;
        obj.r = document.size;
        return obj;
    }

    public static yt5 c(TLRPC.PhotoSize photoSize, TLRPC.Document document) {
        if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !(photoSize instanceof TLRPC.TL_photoPathSize)) {
            if (photoSize != null && document != null) {
                return h(photoSize.location, photoSize.size, null, document, null, 1, document.dc_id, null, photoSize.type);
            }
            return null;
        }
        ?? obj = new Object();
        obj.k = photoSize;
        return obj;
    }

    public static yt5 d(TLRPC.VideoSize videoSize, TLRPC.Document document) {
        if (videoSize != null && document != null) {
            yt5 h = h(videoSize.location, videoSize.size, null, document, null, 1, document.dc_id, null, videoSize.type);
            if ("f".equals(videoSize.type)) {
                h.p = (byte) 1;
                return h;
            }
            h.p = (byte) 2;
            return h;
        }
        return null;
    }

    public static yt5 e(TLRPC.FileLocation fileLocation) {
        if (fileLocation == null) {
            return null;
        }
        ?? obj = new Object();
        TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
        obj.f = tL_fileLocationToBeDeprecated;
        tL_fileLocationToBeDeprecated.local_id = fileLocation.local_id;
        tL_fileLocationToBeDeprecated.volume_id = fileLocation.volume_id;
        tL_fileLocationToBeDeprecated.secret = fileLocation.secret;
        tL_fileLocationToBeDeprecated.dc_id = fileLocation.dc_id;
        return obj;
    }

    public static yt5 f(TLRPC.PhotoSize photoSize, TLObject tLObject) {
        if (tLObject instanceof TLRPC.Photo) {
            return i(photoSize, (TLRPC.Photo) tLObject);
        }
        if (tLObject instanceof TLRPC.Document) {
            return c(photoSize, (TLRPC.Document) tLObject);
        }
        if (!(tLObject instanceof TLRPC.Message)) {
            return null;
        }
        if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !(photoSize instanceof TLRPC.TL_photoPathSize)) {
            return null;
        }
        ?? obj = new Object();
        obj.k = photoSize;
        return obj;
    }

    public static yt5 g(String str) {
        if (str == null) {
            return null;
        }
        ?? obj = new Object();
        obj.g = str;
        return obj;
    }

    public static yt5 h(TLRPC.FileLocation fileLocation, int i, TLRPC.Photo photo, TLRPC.Document document, p5c p5cVar, int i2, int i3, x7c x7cVar, String str) {
        if (fileLocation != null) {
            if (photo != null || p5cVar != null || x7cVar != null || document != null) {
                ?? obj = new Object();
                obj.a = i3;
                obj.l = photo;
                obj.r = i;
                obj.n = p5cVar;
                obj.m = i2;
                obj.o = x7cVar;
                if (fileLocation instanceof TLRPC.TL_fileLocationToBeDeprecated) {
                    obj.f = (TLRPC.TL_fileLocationToBeDeprecated) fileLocation;
                    if (photo != null) {
                        obj.b = photo.file_reference;
                        obj.e = photo.access_hash;
                        obj.s = photo.id;
                        obj.u = str;
                        return obj;
                    }
                    if (document != null) {
                        obj.b = document.file_reference;
                        obj.e = document.access_hash;
                        obj.t = document.id;
                        obj.u = str;
                    }
                    return obj;
                }
                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = new TLRPC.TL_fileLocationToBeDeprecated();
                obj.f = tL_fileLocationToBeDeprecated;
                tL_fileLocationToBeDeprecated.local_id = fileLocation.local_id;
                tL_fileLocationToBeDeprecated.volume_id = fileLocation.volume_id;
                tL_fileLocationToBeDeprecated.secret = fileLocation.secret;
                obj.a = fileLocation.dc_id;
                obj.b = fileLocation.file_reference;
                obj.c = fileLocation.key;
                obj.d = fileLocation.iv;
                obj.e = fileLocation.secret;
                return obj;
            }
            return null;
        }
        return null;
    }

    public static yt5 i(TLRPC.PhotoSize photoSize, TLRPC.Photo photo) {
        if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !(photoSize instanceof TLRPC.TL_photoPathSize)) {
            if (photoSize != null && photo != null) {
                int i = photo.dc_id;
                if (i == 0) {
                    i = photoSize.location.dc_id;
                }
                return h(photoSize.location, photoSize.size, photo, null, null, 1, i, null, photoSize.type);
            }
            return null;
        }
        ?? obj = new Object();
        obj.k = photoSize;
        return obj;
    }

    public static yt5 j(TLRPC.VideoSize videoSize, TLRPC.Photo photo) {
        if (videoSize != null && photo != null) {
            yt5 h = h(videoSize.location, videoSize.size, photo, null, null, 1, photo.dc_id, null, videoSize.type);
            h.p = (byte) 2;
            if ((videoSize.flags & 1) != 0) {
                h.j = (int) (videoSize.video_start_ts * 1000.0d);
            }
            return h;
        }
        return null;
    }

    public static yt5 k(TLRPC.PhotoSize photoSize, TLRPC.Document document, int i) {
        x7c x7cVar;
        if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !(photoSize instanceof TLRPC.TL_photoPathSize)) {
            if (photoSize != null && document != null) {
                Pattern pattern = sy6.X1;
                int i2 = 0;
                while (true) {
                    if (i2 >= document.attributes.size()) {
                        break;
                    }
                    TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i2);
                    if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                        x7c x7cVar2 = documentAttribute.stickerset;
                        if (!(x7cVar2 instanceof e8c)) {
                            x7cVar = x7cVar2;
                        }
                    } else {
                        i2++;
                    }
                }
                x7cVar = null;
                if (x7cVar != null) {
                    yt5 h = h(photoSize.location, photoSize.size, null, null, null, 1, document.dc_id, x7cVar, photoSize.type);
                    if (photoSize.type.equalsIgnoreCase("a")) {
                        h.p = (byte) 1;
                    } else if (photoSize.type.equalsIgnoreCase("v")) {
                        h.p = (byte) 2;
                    }
                    h.q = i;
                    return h;
                }
            }
            return null;
        }
        ?? obj = new Object();
        obj.k = photoSize;
        return obj;
    }

    public static defpackage.yt5 l(int r11, int r12, defpackage.qzc r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yt5.l(int, int, qzc):yt5");
    }

    public static yt5 m(int i, int i2, TLObject tLObject) {
        if (tLObject instanceof qzc) {
            return l(i, i2, (qzc) tLObject);
        }
        if (tLObject instanceof tub) {
            return a(i2, (tub) tLObject);
        }
        return null;
    }

    public static yt5 n(qzc qzcVar) {
        return m(b6f.w0, 2, qzcVar);
    }

    public static yt5 o(String str) {
        if (str == null) {
            return null;
        }
        ?? obj = new Object();
        obj.g = str;
        obj.p = (byte) 2;
        return obj;
    }

    public static yt5 p(zuf zufVar) {
        if (zufVar == null) {
            return null;
        }
        ?? obj = new Object();
        if (zufVar.f) {
            obj.g = zufVar.a;
            return obj;
        }
        obj.v = zufVar;
        obj.r = zufVar.d;
        return obj;
    }

    public static java.lang.String s(java.lang.Object r4, java.lang.Object r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yt5.s(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.String");
    }

    public final String q(Object obj, Object obj2, boolean z) {
        int i;
        if (this.h != null) {
            return this.h.b.dc_id + "_" + this.h.b.id;
        }
        TLRPC.PhotoSize photoSize = this.k;
        if (!(photoSize instanceof TLRPC.TL_photoStrippedSize) && !(photoSize instanceof TLRPC.TL_photoPathSize)) {
            if (this.f != null) {
                return this.f.volume_id + "_" + this.f.local_id;
            }
            zuf zufVar = this.v;
            if (zufVar != null) {
                return Utilities.a(zufVar.a);
            }
            TLRPC.Document document = this.i;
            if (document != null) {
                if (!z && (document instanceof zs3)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(this.i.dc_id);
                    sb.append("_");
                    sb.append(this.i.id);
                    sb.append("_");
                    hsc hscVar = ((zs3) document).a;
                    sb.append(aje.p0(hscVar));
                    sb.append("_");
                    sb.append(hscVar.accent_color);
                    sb.append("_");
                    int i2 = 0;
                    if (hscVar.message_colors.size() > 1) {
                        i = hscVar.message_colors.get(1).intValue();
                    } else {
                        i = 0;
                    }
                    sb.append(i);
                    sb.append("_");
                    if (hscVar.message_colors.size() > 0) {
                        i2 = hscVar.message_colors.get(0).intValue();
                    }
                    sb.append(i2);
                    return sb.toString();
                } else if (document.id != 0 && document.dc_id != 0) {
                    return this.i.dc_id + "_" + this.i.id;
                } else {
                    return null;
                }
            }
            String str = this.g;
            if (str != null) {
                return Utilities.a(str);
            }
            return null;
        } else if (photoSize.bytes.length > 0) {
            if (obj2 != 0) {
                this = obj2;
            }
            return s(obj, this, photoSize);
        } else {
            return null;
        }
    }

    public final long r() {
        int i;
        TLRPC.PhotoSize photoSize = this.k;
        if (photoSize != null) {
            i = photoSize.size;
        } else {
            r6a r6aVar = this.h;
            if (r6aVar != null) {
                rmc rmcVar = r6aVar.b;
                if (rmcVar != null) {
                    return rmcVar.size;
                }
            } else {
                TLRPC.Document document = this.i;
                if (document != null) {
                    return document.size;
                }
                zuf zufVar = this.v;
                if (zufVar != null) {
                    i = zufVar.d;
                }
            }
            return this.r;
        }
        return i;
    }
}
