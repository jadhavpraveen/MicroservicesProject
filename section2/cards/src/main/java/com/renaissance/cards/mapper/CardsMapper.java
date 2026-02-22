package com.renaissance.cards.mapper;

import com.renaissance.cards.dto.CardsDto;
import com.renaissance.cards.entity.Cards;

public class CardsMapper {
    // This class is responsible for mapping between the Cards entity and the CardsDto data transfer object
    // It provides methods to convert from Loans to CardsDto and vice versa

    /**
     * Converts a LoansDto object to a Loans entity object.
     * @param cardsDto The CardsDto object to be converted.
     * @return The corresponding Loans entity object.
     */
    public static CardsDto mapToCardsDto(Cards cards, CardsDto cardsDto) {
        // Create a new cardsDto object using the builder pattern
        cardsDto.setMobileNumber(cards.getMobileNumber());
        cardsDto.setCardNumber(cards.getCardNumber());
        cardsDto.setCardType(cards.getCardType());
        cardsDto.setTotalLimit(cards.getTotalLimit());
        cardsDto.setAmountUsed(cards.getAmountUsed());
        cardsDto.setAvailableAmount(cards.getAvailableAmount());

        return cardsDto;
    }

    /**
     * Converts a Cards entity object to a CardsDto object.
     *
     * @param cards The Cards entity object to be converted.
     * @return The corresponding Cards oject.
     */
    public static Cards mapToCards(CardsDto cardsDto, Cards cards) {
        // Create a new Cards object using the builder pattern
        cards.setMobileNumber(cardsDto.getMobileNumber());
        cards.setCardNumber(cardsDto.getCardNumber());
        cards.setCardType(cardsDto.getCardType());
        cards.setTotalLimit(cardsDto.getTotalLimit());
        cards.setAmountUsed(cardsDto.getAmountUsed());
        cards.setAvailableAmount(cardsDto.getAvailableAmount());
        return cards;
    }
}
