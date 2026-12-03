package defpackage;

import android.content.Intent;
import android.media.Rating;
import android.media.session.MediaSession;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.ParcelImpl;
import java.util.ArrayList;
public final class y07 extends MediaSession.Callback {
    public final byte a;
    public final Object b;

    public y07(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void c(String str, Bundle bundle, ResultReceiver resultReceiver) {
        k17 k17Var;
        IBinder asBinder;
        akc akcVar;
        c17 b = b();
        if (b == null) {
            return;
        }
        Bundle o = gic.o(bundle);
        e(b);
        try {
            if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                if (resultReceiver != null) {
                    Bundle bundle2 = new Bundle();
                    l17 l17Var = b.c;
                    ho5 a = l17Var.a();
                    if (a == null) {
                        asBinder = null;
                    } else {
                        asBinder = a.asBinder();
                    }
                    bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", asBinder);
                    synchronized (l17Var.a) {
                        akcVar = l17Var.d;
                    }
                    if (akcVar != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putParcelable("a", new ParcelImpl(akcVar));
                        bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                    }
                    resultReceiver.send(0, bundle2);
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                if (o != null) {
                    ((z07) this.b).c((jw6) yye.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), jw6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                if (o != null) {
                    ((z07) this.b).d((jw6) yye.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), jw6.CREATOR), o.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX"));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                if (o != null) {
                    ((z07) this.b).E((jw6) yye.a(o.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION"), jw6.CREATOR));
                }
            } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT")) {
                ArrayList arrayList = b.h;
                if (arrayList != null && o != null) {
                    int i = o.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1);
                    if (i >= 0 && i < arrayList.size()) {
                        k17Var = (k17) arrayList.get(i);
                    } else {
                        k17Var = null;
                    }
                    if (k17Var != null) {
                        ((z07) this.b).E(k17Var.a);
                    }
                }
            } else {
                ((z07) this.b).e(str, o, resultReceiver);
            }
        } catch (BadParcelableException unused) {
            amd.c("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        b.d(null);
    }

    public static void d(a17 a17Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = a17Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                Log.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        a17Var.e(new o27(str, -1, -1));
    }

    public static void e(c17 c17Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return;
        }
        MediaSession mediaSession = c17Var.a;
        String str = null;
        if (i >= 24) {
            try {
                str = (String) mediaSession.getClass().getMethod("getCallingPackage", null).invoke(mediaSession, null);
            } catch (Exception e) {
                amd.d("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = "android.media.session.MediaController";
        }
        c17Var.d(new n27(str, -1, -1));
    }

    public final a17 a() {
        a17 a17Var;
        synchronized (((z07) this.b).b) {
            a17Var = (a17) ((z07) this.b).d.get();
        }
        if (a17Var != null && ((z07) this.b) == a17Var.b()) {
            return a17Var;
        }
        return null;
    }

    public final c17 b() {
        c17 c17Var;
        synchronized (((z07) this.b).b) {
            c17Var = (c17) ((z07) this.b).d.get();
        }
        if (c17Var != null && ((z07) this.b) == c17Var.b()) {
            return c17Var;
        }
        return null;
    }

    @Override
    public final void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        int i;
        IBinder asBinder;
        akc akcVar;
        switch (this.a) {
            case 0:
                c(str, bundle, resultReceiver);
                return;
            default:
                a17 a = a();
                if (a != null) {
                    n17.E(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.command.GET_EXTRA_BINDER")) {
                            Bundle bundle2 = new Bundle();
                            MediaSessionCompat$Token mediaSessionCompat$Token = a.c;
                            io5 a2 = mediaSessionCompat$Token.a();
                            if (a2 == null) {
                                asBinder = null;
                            } else {
                                asBinder = a2.asBinder();
                            }
                            bundle2.putBinder("android.support.v4.media.session.EXTRA_BINDER", asBinder);
                            synchronized (mediaSessionCompat$Token.a) {
                                akcVar = mediaSessionCompat$Token.d;
                            }
                            if (akcVar != null) {
                                Bundle bundle3 = new Bundle();
                                bundle3.putParcelable("a", new ParcelImpl(akcVar));
                                bundle2.putParcelable("android.support.v4.media.session.SESSION_TOKEN2", bundle3);
                            }
                            resultReceiver.send(0, bundle2);
                        } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM")) {
                            MediaDescriptionCompat mediaDescriptionCompat = (MediaDescriptionCompat) bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION");
                        } else if (str.equals("android.support.v4.media.session.command.ADD_QUEUE_ITEM_AT")) {
                            MediaDescriptionCompat mediaDescriptionCompat2 = (MediaDescriptionCompat) bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION");
                            bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX");
                        } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM")) {
                            MediaDescriptionCompat mediaDescriptionCompat3 = (MediaDescriptionCompat) bundle.getParcelable("android.support.v4.media.session.command.ARGUMENT_MEDIA_DESCRIPTION");
                        } else if (str.equals("android.support.v4.media.session.command.REMOVE_QUEUE_ITEM_AT") && a.g != null && (i = bundle.getInt("android.support.v4.media.session.command.ARGUMENT_INDEX", -1)) >= 0 && i < a.g.size()) {
                            MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem = (MediaSessionCompat$QueueItem) a.g.get(i);
                        }
                    } catch (BadParcelableException unused) {
                        Log.e("MediaSessionCompat", "Could not unparcel the extra data.");
                    }
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onCustomAction(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                z07 z07Var = (z07) obj;
                c17 b2 = b();
                if (b2 != null) {
                    Bundle o = gic.o(bundle);
                    e(b2);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            if (o != null) {
                                z07Var.v((Uri) o.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), gic.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE")) {
                            z07Var.w();
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                            if (o != null) {
                                z07Var.x(o.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID"), gic.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                            if (o != null) {
                                z07Var.A(o.getString("android.support.v4.media.session.action.ARGUMENT_QUERY"), gic.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                            if (o != null) {
                                z07Var.D((Uri) o.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI"), gic.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS")));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                            if (o != null) {
                                o.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                            if (o != null) {
                                z07Var.M(o.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                            if (o != null) {
                                z07Var.P(o.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                            if (o != null) {
                                gic.o(o.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                                z07Var.L((d89) yye.a(o.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING"), d89.CREATOR));
                            }
                        } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                            if (o != null) {
                                z07Var.J(o.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f));
                            }
                        } else {
                            z07Var.g(str, o);
                        }
                    } catch (BadParcelableException unused) {
                        amd.c("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    b2.d(null);
                    return;
                }
                return;
            default:
                z07 z07Var2 = (z07) obj;
                a17 a = a();
                if (a != null) {
                    n17.E(bundle);
                    d(a);
                    try {
                        if (str.equals("android.support.v4.media.session.action.PLAY_FROM_URI")) {
                            Uri uri = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                            n17.E(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                        } else if (!str.equals("android.support.v4.media.session.action.PREPARE")) {
                            if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_MEDIA_ID")) {
                                String string = bundle.getString("android.support.v4.media.session.action.ARGUMENT_MEDIA_ID");
                                Bundle bundle2 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                n17.E(bundle2);
                                z07Var2.x(string, bundle2);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_SEARCH")) {
                                String string2 = bundle.getString("android.support.v4.media.session.action.ARGUMENT_QUERY");
                                Bundle bundle3 = bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS");
                                n17.E(bundle3);
                                z07Var2.A(string2, bundle3);
                            } else if (str.equals("android.support.v4.media.session.action.PREPARE_FROM_URI")) {
                                Uri uri2 = (Uri) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_URI");
                                n17.E(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_CAPTIONING_ENABLED")) {
                                bundle.getBoolean("android.support.v4.media.session.action.ARGUMENT_CAPTIONING_ENABLED");
                            } else if (str.equals("android.support.v4.media.session.action.SET_REPEAT_MODE")) {
                                z07Var2.M(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_REPEAT_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_SHUFFLE_MODE")) {
                                z07Var2.P(bundle.getInt("android.support.v4.media.session.action.ARGUMENT_SHUFFLE_MODE"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_RATING")) {
                                RatingCompat ratingCompat = (RatingCompat) bundle.getParcelable("android.support.v4.media.session.action.ARGUMENT_RATING");
                                n17.E(bundle.getBundle("android.support.v4.media.session.action.ARGUMENT_EXTRAS"));
                            } else if (str.equals("android.support.v4.media.session.action.SET_PLAYBACK_SPEED")) {
                                bundle.getFloat("android.support.v4.media.session.action.ARGUMENT_PLAYBACK_SPEED", 1.0f);
                            } else {
                                z07Var2.f(str);
                            }
                        }
                    } catch (BadParcelableException unused2) {
                        Log.e("MediaSessionCompat", "Could not unparcel the data.");
                    }
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onFastForward() {
        switch (this.a) {
            case 0:
                c17 b = b();
                if (b != null) {
                    e(b);
                    ((z07) this.b).h();
                    b.d(null);
                    return;
                }
                return;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean onMediaButtonEvent(Intent intent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    boolean i = ((z07) obj).i(intent);
                    b2.d(null);
                    if (i || super.onMediaButtonEvent(intent)) {
                        return true;
                    }
                }
                return false;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    boolean i2 = ((z07) obj).i(intent);
                    a.e(null);
                    if (i2 || super.onMediaButtonEvent(intent)) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void onPause() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((z07) obj).k();
                    b2.d(null);
                    return;
                }
                return;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    ((z07) obj).k();
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onPlay() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((z07) obj).n();
                    b2.d(null);
                    return;
                }
                return;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    ((z07) obj).n();
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onPlayFromMediaId(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    Bundle o = gic.o(bundle);
                    e(b2);
                    ((z07) obj).q(str, o);
                    b2.d(null);
                    return;
                }
                return;
            default:
                a17 a = a();
                if (a != null) {
                    n17.E(bundle);
                    d(a);
                    ((z07) obj).q(str, bundle);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onPlayFromSearch(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    Bundle o = gic.o(bundle);
                    e(b2);
                    ((z07) obj).u(str, o);
                    b2.d(null);
                    return;
                }
                return;
            default:
                a17 a = a();
                if (a != null) {
                    n17.E(bundle);
                    d(a);
                    ((z07) obj).t(str);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onPlayFromUri(Uri uri, Bundle bundle) {
        switch (this.a) {
            case 0:
                c17 b = b();
                if (b != null) {
                    Bundle o = gic.o(bundle);
                    e(b);
                    ((z07) this.b).v(uri, o);
                    b.d(null);
                    return;
                }
                return;
            default:
                a17 a = a();
                if (a != null) {
                    n17.E(bundle);
                    d(a);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onPrepare() {
        switch (this.a) {
            case 0:
                c17 b = b();
                if (b != null) {
                    e(b);
                    ((z07) this.b).w();
                    b.d(null);
                    return;
                }
                return;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onPrepareFromMediaId(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    Bundle o = gic.o(bundle);
                    e(b2);
                    ((z07) obj).x(str, o);
                    b2.d(null);
                    return;
                }
                return;
            default:
                a17 a = a();
                if (a != null) {
                    n17.E(bundle);
                    d(a);
                    ((z07) obj).x(str, bundle);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onPrepareFromSearch(String str, Bundle bundle) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    Bundle o = gic.o(bundle);
                    e(b2);
                    ((z07) obj).A(str, o);
                    b2.d(null);
                    return;
                }
                return;
            default:
                a17 a = a();
                if (a != null) {
                    n17.E(bundle);
                    d(a);
                    ((z07) obj).A(str, bundle);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onPrepareFromUri(Uri uri, Bundle bundle) {
        switch (this.a) {
            case 0:
                c17 b = b();
                if (b != null) {
                    Bundle o = gic.o(bundle);
                    e(b);
                    ((z07) this.b).D(uri, o);
                    b.d(null);
                    return;
                }
                return;
            default:
                a17 a = a();
                if (a != null) {
                    n17.E(bundle);
                    d(a);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onRewind() {
        switch (this.a) {
            case 0:
                c17 b = b();
                if (b != null) {
                    e(b);
                    ((z07) this.b).F();
                    b.d(null);
                    return;
                }
                return;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onSeekTo(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((z07) obj).G(j);
                    b2.d(null);
                    return;
                }
                return;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    ((z07) obj).G(j);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onSetPlaybackSpeed(float f) {
        switch (this.a) {
            case 0:
                c17 b = b();
                if (b != null) {
                    e(b);
                    ((z07) this.b).J(f);
                    b.d(null);
                    return;
                }
                return;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onSetRating(Rating rating) {
        d89 d89Var;
        d89 d89Var2;
        RatingCompat ratingCompat;
        float f;
        float f2 = 0.0f;
        switch (this.a) {
            case 0:
                c17 b = b();
                if (b != null) {
                    e(b);
                    z07 z07Var = (z07) this.b;
                    if (rating != null) {
                        int ratingStyle = rating.getRatingStyle();
                        if (rating.isRated()) {
                            switch (ratingStyle) {
                                case 1:
                                    if (rating.hasHeart()) {
                                        f2 = 1.0f;
                                    }
                                    d89Var = new d89(1, f2);
                                    d89Var.getClass();
                                    d89Var.c = rating;
                                    break;
                                case 2:
                                    if (rating.isThumbUp()) {
                                        f2 = 1.0f;
                                    }
                                    d89Var2 = new d89(2, f2);
                                    d89Var = d89Var2;
                                    d89Var.getClass();
                                    d89Var.c = rating;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    d89Var = d89.d(rating.getStarRating(), ratingStyle);
                                    d89Var.getClass();
                                    d89Var.c = rating;
                                    break;
                                case 6:
                                    d89Var = d89.c(rating.getPercentRating());
                                    d89Var.getClass();
                                    d89Var.c = rating;
                                    break;
                            }
                            z07Var.K(d89Var);
                            b.d(null);
                            return;
                        }
                        switch (ratingStyle) {
                            case 1:
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                                d89Var2 = new d89(ratingStyle, -1.0f);
                                d89Var = d89Var2;
                                break;
                            default:
                                d89Var = null;
                                break;
                        }
                        d89Var.getClass();
                        d89Var.c = rating;
                        z07Var.K(d89Var);
                        b.d(null);
                        return;
                    }
                    d89Var = null;
                    z07Var.K(d89Var);
                    b.d(null);
                    return;
                }
                return;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    if (rating != null) {
                        int b2 = c89.b(rating);
                        if (c89.e(rating)) {
                            switch (b2) {
                                case 1:
                                    if (c89.d(rating)) {
                                        f2 = 1.0f;
                                    }
                                    ratingCompat = new RatingCompat(1, f2);
                                    ratingCompat.getClass();
                                    break;
                                case 2:
                                    if (c89.f(rating)) {
                                        f2 = 1.0f;
                                    }
                                    ratingCompat = new RatingCompat(2, f2);
                                    ratingCompat.getClass();
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                    float c = c89.c(rating);
                                    if (b2 != 3) {
                                        if (b2 != 4) {
                                            if (b2 != 5) {
                                                Log.e("Rating", "Invalid rating style (" + b2 + ") for a star rating");
                                                ratingCompat = null;
                                                ratingCompat.getClass();
                                                break;
                                            } else {
                                                f = 5.0f;
                                            }
                                        } else {
                                            f = 4.0f;
                                        }
                                    } else {
                                        f = 3.0f;
                                    }
                                    if (c >= 0.0f && c <= f) {
                                        ratingCompat = new RatingCompat(b2, c);
                                        ratingCompat.getClass();
                                    } else {
                                        Log.e("Rating", "Trying to set out of range star-based rating");
                                        ratingCompat = null;
                                        ratingCompat.getClass();
                                    }
                                    break;
                                case 6:
                                    float a2 = c89.a(rating);
                                    if (a2 >= 0.0f && a2 <= 100.0f) {
                                        ratingCompat = new RatingCompat(6, a2);
                                        ratingCompat.getClass();
                                    } else {
                                        Log.e("Rating", "Invalid percentage-based rating value");
                                        ratingCompat = null;
                                        ratingCompat.getClass();
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            switch (b2) {
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                    ratingCompat = new RatingCompat(b2, -1.0f);
                                    break;
                                default:
                                    ratingCompat = null;
                                    break;
                            }
                            ratingCompat.getClass();
                        }
                    }
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onSkipToNext() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((z07) obj).S();
                    b2.d(null);
                    return;
                }
                return;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    ((z07) obj).S();
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onSkipToPrevious() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((z07) obj).V();
                    b2.d(null);
                    return;
                }
                return;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    ((z07) obj).V();
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onSkipToQueueItem(long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c17 b2 = b();
                if (b2 != null) {
                    e(b2);
                    ((z07) obj).Y(j);
                    b2.d(null);
                    return;
                }
                return;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    ((z07) obj).Y(j);
                    a.e(null);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onStop() {
        switch (this.a) {
            case 0:
                c17 b = b();
                if (b != null) {
                    e(b);
                    ((z07) this.b).b0();
                    b.d(null);
                    return;
                }
                return;
            default:
                a17 a = a();
                if (a != null) {
                    d(a);
                    a.e(null);
                    return;
                }
                return;
        }
    }
}
