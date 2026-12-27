package org.telegram.utils.twidget;
public final class g implements i7f, h7f {
    public final Object a;

    public g(Object obj) {
        this.a = obj;
    }

    @Override
    public final void a(byte[] bArr) {
        WidgetEngineBackend.k((WidgetEngineBackend) this.a, bArr);
    }

    @Override
    public final void mo21run() {
        WidgetEngineBackend.m((i7f) this.a);
    }
}
