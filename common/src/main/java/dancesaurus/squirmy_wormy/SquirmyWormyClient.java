package dancesaurus.squirmy_wormy;

import dancesaurus.squirmy_wormy.entities.client.EarthwormRenderer;

import static dancesaurus.squirmy_wormy.platform.Services.CLIENT;

public class SquirmyWormyClient {
	public static void initialize() {
		CLIENT.registerEntityRenderer(ModEntities.EARTHWORM, EarthwormRenderer::new);
	}
}
