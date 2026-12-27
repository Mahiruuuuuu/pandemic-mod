package com.pandemic.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;

import com.pandemic.MoonEntity;
import com.pandemic.Pandemic;

public class MoonRenderer extends MobRenderer<MoonEntity, LivingEntityRenderState, MoonModel> {
	private static final Identifier TEXTURE = Pandemic.id("textures/entity/moon.png");

	public MoonRenderer(EntityRendererProvider.Context context) {
		super(context, new MoonModel(context.bakeLayer(PandemicClient.MOON)), 0.0F);
		// Drawn a second time as "eyes" so it glows in the dark.
		RenderType glow = RenderTypes.eyes(TEXTURE);
		this.addLayer(new EyesLayer<LivingEntityRenderState, MoonModel>(this) {
			@Override
			public RenderType renderType() {
				return glow;
			}
		});
	}

	@Override
	public LivingEntityRenderState createRenderState() {
		return new LivingEntityRenderState();
	}

	@Override
	public Identifier getTextureLocation(LivingEntityRenderState state) {
		return TEXTURE;
	}
}
