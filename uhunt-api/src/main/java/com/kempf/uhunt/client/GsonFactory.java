package com.kempf.uhunt.client;

import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.kempf.uhunt.EnrichedSubmission;
import com.kempf.uhunt.Language;
import com.kempf.uhunt.Submission;
import com.kempf.uhunt.Verdict;

/**
  * @since Feb 13, 2018
  * @author anacharis
  */

public class GsonFactory {
	private static Gson gson;

	static {
		GsonBuilder gsonBuilder = new GsonBuilder();

		gsonBuilder.registerTypeAdapter( Language.class, new LanguageDeserializer() );
		gsonBuilder.registerTypeAdapter( Verdict.class, new VerdictDeserializer() );
		gsonBuilder.registerTypeAdapter( Submission.class, new SubmissionDeserializer() );
		gsonBuilder.registerTypeAdapter( EnrichedSubmission.class, new EnrichedSubmissionDeserialiser() );

		gson = gsonBuilder.create();
	}

	public static Gson getGson() {
		return gson;
	}

	private static class SubmissionDeserializer implements JsonDeserializer<Submission> {

		@Override
		public Submission deserialize( JsonElement json, Type typeOfT, JsonDeserializationContext context ) throws JsonParseException {
			if ( json.isJsonArray() ) {
				JsonArray jar = json.getAsJsonArray();
				Submission sub = new Submission();

				sub.setSubId( jar.get( 0 ).getAsInt() );
				sub.setProblemId( jar.get( 1 ).getAsInt() );
				sub.setVerdict( Verdict.fromCode( jar.get( 2 ).getAsInt() ) );
				sub.setRunTime( jar.get( 3 ).getAsInt() );
				sub.setSubTime( LocalDateTime.ofEpochSecond( jar.get( 4 ).getAsInt(), 0, ZoneOffset.ofHours( -4 ) ) );
				sub.setLanguage( Language.fromCode( jar.get( 5 ).getAsInt() ) );
				sub.setSubRank( jar.get( 6 ).getAsInt() );

				return sub;
			}

			return new Submission();
		}

	}

	private static class LanguageDeserializer implements JsonDeserializer<Language> {

		@Override
		public Language deserialize( JsonElement json, Type typeOfT, JsonDeserializationContext context ) throws JsonParseException {
			return Language.fromCode( json.getAsInt() );
		}

	}

	private static class VerdictDeserializer implements JsonDeserializer<Verdict> {

		@Override
		public Verdict deserialize( JsonElement json, Type typeOfT, JsonDeserializationContext context ) throws JsonParseException {
			return Verdict.fromCode( json.getAsInt() );
		}

	}

	private static class EnrichedSubmissionDeserialiser implements JsonDeserializer<EnrichedSubmission> {

		@Override
		public EnrichedSubmission deserialize( JsonElement json, Type typeOfT, JsonDeserializationContext context )
				throws JsonParseException {

			EnrichedSubmission sub = new EnrichedSubmission();

			if ( json.isJsonObject() ) {
				JsonObject object = json.getAsJsonObject();
				sub.setToken( object.get( "id" ).getAsLong() );
				
				object = object.get( "msg" ).getAsJsonObject();
				sub.setSubId( object.get( "sid" ).getAsInt() );
				sub.setProblemId( object.get( "pid" ).getAsInt() );
				sub.setVerdict( Verdict.fromCode( object.get( "ver" ).getAsInt() ) );
				sub.setRunTime( object.get( "run" ).getAsInt() );
				sub.setSubTime( LocalDateTime.ofEpochSecond( object.get( "sbt" ).getAsInt(), 0, ZoneOffset.ofHours( -4 ) ) );
				sub.setLanguage( Language.fromCode( object.get( "lan" ).getAsInt() ) );
				sub.setSubRank( object.get( "rank" ).getAsInt() );
				sub.setUhuntId( object.get( "uid" ).getAsInt() );
				sub.setUname( object.get( "uname" ).getAsString() );
				sub.setUvaName( object.get( "name" ).getAsString() );
			}

			return sub;
		}

	}

}
