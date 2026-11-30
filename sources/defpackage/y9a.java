package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class y9a implements Runnable {
    public final u8a E;
    public final long F;
    public final long G;
    public final long H;
    public final k97 I;
    public final boolean J;
    public final Object K;
    public final Object L;
    public final Object M;
    public final Object N;
    public final Object O;
    public final byte a = 1;
    public final String b;
    public final long c;
    public final int d;
    public final k5 e;
    public final a77 f;
    public final boolean h;
    public final a77 n;
    public final a77 r;
    public final boolean s;
    public final int w;
    public final TL_stories.StoryItem x;
    public final ru1 y;

    public y9a(int i, int i2, long j, long j2, long j3, long j4, k5 k5Var, ru1 ru1Var, a77 a77Var, a77 a77Var2, a77 a77Var3, k97 k97Var, u8a u8aVar, nic nicVar, CharSequence charSequence, String str, String str2, ArrayList arrayList, TLRPC.Photo photo, TL_stories.StoryItem storyItem, boolean z, boolean z2, boolean z3) {
        this.K = nicVar;
        this.b = str;
        this.c = j;
        this.d = i;
        this.e = k5Var;
        this.L = str2;
        this.M = photo;
        this.N = charSequence;
        this.f = a77Var;
        this.h = z;
        this.n = a77Var2;
        this.r = a77Var3;
        this.O = arrayList;
        this.s = z2;
        this.w = i2;
        this.x = storyItem;
        this.y = ru1Var;
        this.E = u8aVar;
        this.F = j2;
        this.G = j3;
        this.H = j4;
        this.I = k97Var;
        this.J = z3;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y9a.run():void");
    }

    public y9a(a77 a77Var, TLRPC.TL_inputPollAnswer tL_inputPollAnswer, k5 k5Var, TLRPC.TL_document tL_document, String str, HashMap hashMap, jba jbaVar, long j, a77 a77Var2, a77 a77Var3, boolean z, int i, int i2, TL_stories.StoryItem storyItem, ru1 ru1Var, u8a u8aVar, boolean z2, long j2, boolean z3, long j3, long j4, k97 k97Var, vl8 vl8Var) {
        this.f = a77Var;
        this.K = tL_inputPollAnswer;
        this.e = k5Var;
        this.L = tL_document;
        this.b = str;
        this.M = hashMap;
        this.N = jbaVar;
        this.c = j;
        this.n = a77Var2;
        this.r = a77Var3;
        this.h = z;
        this.d = i;
        this.w = i2;
        this.x = storyItem;
        this.y = ru1Var;
        this.E = u8aVar;
        this.s = z2;
        this.F = j2;
        this.J = z3;
        this.G = j3;
        this.H = j4;
        this.I = k97Var;
        this.O = vl8Var;
    }
}
