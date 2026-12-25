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
public class z97 {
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
    public y97 k;
    public nb7 l;

    public z97(Context context, String str) {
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

    public final y97 b() {
        y97 y97Var;
        synchronized (this.d) {
            y97Var = this.k;
        }
        return y97Var;
    }

    public nb7 c() {
        nb7 nb7Var;
        synchronized (this.d) {
            nb7Var = this.l;
        }
        return nb7Var;
    }

    public final void d(y97 y97Var, Handler handler) {
        x97 x97Var;
        synchronized (this.d) {
            this.k = y97Var;
            MediaSession mediaSession = this.a;
            if (y97Var == null) {
                x97Var = null;
            } else {
                x97Var = (x97) y97Var.e;
            }
            mediaSession.setCallback(x97Var, handler);
            if (y97Var != null) {
                y97Var.c0(this, handler);
            }
        }
    }

    public void e(nb7 nb7Var) {
        synchronized (this.d) {
            this.l = nb7Var;
        }
    }
}
