package defpackage;

import android.content.Context;
import android.media.session.MediaSession;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.PlaybackStateCompat;
import android.support.v4.media.session.d;
import java.util.ArrayList;
public class w27 {
    public final MediaSession a;
    public final d b;
    public final MediaSessionCompat$Token c;
    public final Object d = new Object();
    public final RemoteCallbackList e = new RemoteCallbackList();
    public PlaybackStateCompat f;
    public ArrayList g;
    public MediaMetadataCompat h;
    public byte i;
    public int j;
    public v27 k;
    public k47 l;

    public w27(Context context, String str) {
        MediaSession a = a(context, str);
        this.a = a;
        d dVar = new d(this);
        this.b = dVar;
        this.c = new MediaSessionCompat$Token(a.getSessionToken(), dVar);
        a.setFlags(3);
    }

    public MediaSession a(Context context, String str) {
        return new MediaSession(context, str);
    }

    public final v27 b() {
        v27 v27Var;
        synchronized (this.d) {
            v27Var = this.k;
        }
        return v27Var;
    }

    public k47 c() {
        k47 k47Var;
        synchronized (this.d) {
            k47Var = this.l;
        }
        return k47Var;
    }

    public final void d(v27 v27Var, Handler handler) {
        u27 u27Var;
        synchronized (this.d) {
            this.k = v27Var;
            MediaSession mediaSession = this.a;
            if (v27Var == null) {
                u27Var = null;
            } else {
                u27Var = (u27) v27Var.e;
            }
            mediaSession.setCallback(u27Var, handler);
            if (v27Var != null) {
                v27Var.c0(this, handler);
            }
        }
    }

    public void e(k47 k47Var) {
        synchronized (this.d) {
            this.l = k47Var;
        }
    }
}
